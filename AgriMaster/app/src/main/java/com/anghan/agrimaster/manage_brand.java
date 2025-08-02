package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Date;

public class manage_brand extends AppCompatActivity {
    boolean isbrandexist;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_brand);


        Dialog progressDialog= new Dialog(manage_brand.this);
        progressDialog.setContentView(R.layout.activity_process_dialog);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        RecyclerView brandrecycler=findViewById(R.id.brandrecycler);
        ArrayList<Model_brand> arrbrandlist=new ArrayList<>();
        TextView err_notdata_available=findViewById(R.id.err_notdata_available);
        Brand_adapter brand_adapter=new Brand_adapter(arrbrandlist,getApplicationContext());
        brandrecycler.setLayoutManager(new LinearLayoutManager(this));
        brandrecycler.setAdapter(brand_adapter);
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Product_Brand").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    err_notdata_available.setVisibility(View.INVISIBLE);
                    arrbrandlist.clear();
                    for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                        Model_brand mymodelbrand=dataSnapshot.getValue(Model_brand.class);
                        arrbrandlist.add(mymodelbrand);
                    }
                    brand_adapter.notifyDataSetChanged();
                }
                else {
                    err_notdata_available.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        EditText txtinputaddbrand=findViewById(R.id.txtinputaddbrand);
        Button btnaddbrand=findViewById(R.id.btnaddbrand);
        btnaddbrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isbrandexist=false;
                Date date=new Date();
                String strbrandname=txtinputaddbrand.getText().toString();
                String strbrandid="brand_"+String.valueOf(date.getTime());

                if (strbrandname.length()>=2){
                    progressDialog.show();
                    Model_brand addbrandmodel=new Model_brand(strbrandid,strbrandname,"Active");
                    database.getReference().child("Product_Brand").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            progressDialog.dismiss();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_brand mymodelbrand=dataSnapshot.getValue(Model_brand.class);
                                if (mymodelbrand.getBrandname().equals(strbrandname)){
                                    isbrandexist=true;
                                    break;
                                }
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                    if (!isbrandexist){
                        database.getReference().child("Product_Brand").child(strbrandid).setValue(addbrandmodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){
                                progressDialog.dismiss();
                                txtinputaddbrand.setText("");
                            }
                        }
                    });
                    }

                }
                else if(strbrandname.equals("")){

                    Toast.makeText(manage_brand.this, "please enter brand name", Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(manage_brand.this, "invalid brand name", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}