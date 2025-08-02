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

public class manage_category extends AppCompatActivity {
    boolean iscategoryexist;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_category);


        Dialog progressDialog= new Dialog(manage_category.this);
        progressDialog.setContentView(R.layout.activity_process_dialog);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));


        RecyclerView categoryrecycler=findViewById(R.id.categoryrecycler);
        ArrayList<Model_category> arrcategorylist=new ArrayList<>();
        TextView err_notdata_available=findViewById(R.id.err_notdata_available);
        Category_adapter brand_adapter=new Category_adapter(arrcategorylist,getApplicationContext());
        categoryrecycler.setLayoutManager(new LinearLayoutManager(this));
        categoryrecycler.setAdapter(brand_adapter);
        FirebaseDatabase database=FirebaseDatabase.getInstance();


        database.getReference().child("Product_Category").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (snapshot.exists()){
                    err_notdata_available.setVisibility(View.INVISIBLE);
                    arrcategorylist.clear();
                    for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                        Model_category mymodelcategory=dataSnapshot.getValue(Model_category.class);
                        arrcategorylist.add(mymodelcategory);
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

        EditText txtinputaddcategory=findViewById(R.id.txtinputcategory);
        Button btnaddcategory=findViewById(R.id.btnaddcategory);
        btnaddcategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iscategoryexist=false;
                Date date=new Date();
                String strcategoryname=txtinputaddcategory.getText().toString();
                String strcategoryid="category_"+String.valueOf(date.getTime());

                if (strcategoryname.length()>=2){
                    progressDialog.show();
                    Model_category addbrandmodel=new Model_category(strcategoryid,strcategoryname,"Active");
                    database.getReference().child("Product_Category").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            progressDialog.dismiss();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_category mymodelcategory=dataSnapshot.getValue(Model_category.class);
                                if (mymodelcategory.getCategoryname().equals(strcategoryname)){
                                    iscategoryexist=true;
                                    break;
                                }
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                    if (!iscategoryexist){
                        database.getReference().child("Product_Category").child(strcategoryid).setValue(addbrandmodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if (task.isSuccessful()){
                                    progressDialog.dismiss();
                                    txtinputaddcategory.setText("");
                                }
                            }
                        });
                    }

                }
                else if(strcategoryname.equals("")){

                    Toast.makeText(manage_category.this, "please enter brand name", Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(manage_category.this, "invalid brand name", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}