package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Deactiveproduct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deactiveproduct);
        RecyclerView productapproverecycler=findViewById(R.id.productdeactiverecycler);
        TextView txtdatanotavailable=findViewById(R.id.txtdatanotavailable);
        ArrayList<Model_Product> arrmainprodlist=new ArrayList<>();
        Product_Adapter product_adapter=new Product_Adapter(arrmainprodlist,getApplicationContext(),"ApprovalProduct");
        productapproverecycler.setLayoutManager(new LinearLayoutManager(Deactiveproduct.this));
        productapproverecycler.setAdapter(product_adapter);

        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please Wait...");
        progressDialog.setMessage("Loading...");
        progressDialog.setCancelable(false);

        progressDialog.show();
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrmainprodlist.clear();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_Product myprodmodel=dataSnapshot.getValue(Model_Product.class);

                    if (myprodmodel.getProduct_status().equals("Deactive")) {
//                        database.getReference().child("Sellers").child(myprodmodel.getSellerid()).child("seller_status").addValueEventListener(new ValueEventListener() {
//                            @Override
//                            public void onDataChange(@NonNull DataSnapshot snapshot55) {
//                                String ststst=snapshot55.getValue(String.class);
//                                if (ststst=="Approved"){
                                    arrmainprodlist.add(myprodmodel);
//                                }
//                            }
//
//                            @Override
//                            public void onCancelled(@NonNull DatabaseError error) {
//
//                            }
//                        });

                    }

                }
                progressDialog.dismiss();
                if (arrmainprodlist.size()==0){
                    txtdatanotavailable.setVisibility(View.VISIBLE);
                }

                product_adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


//        -------------------------------------------------------------
//        database.getReference().child("Sellers").child(myprodmodel.getSellerid()).child("seller_status").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull DataSnapshot snapshot11) {
//                String strstatus=snapshot11.getValue(String.class);
//                if (strstatus=="Approved"){
//                    if (myprodmodel.getProduct_status().equals("Deactive")){
//                        arrmainprodlist.add(myprodmodel);
//                    }
//                }
//            }
//
//            @Override
//            public void onCancelled(@NonNull DatabaseError error) {
//
//            }
//        });
//        -------------------------------------------------------------
    }
}