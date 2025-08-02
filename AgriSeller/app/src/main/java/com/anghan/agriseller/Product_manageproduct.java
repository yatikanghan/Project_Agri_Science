package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Product_manageproduct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_manageproduct);
        RecyclerView recyclerproductapproval=findViewById(R.id.recyclerproductmanage);
        ArrayList<Model_Product> arrmainprodlist=new ArrayList<>();
        Product_Adapter product_adapter=new Product_Adapter(arrmainprodlist,getApplicationContext(),"ManageProduct");
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        recyclerproductapproval.setLayoutManager(layoutManager);
        recyclerproductapproval.setAdapter(product_adapter);
        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String strsellerid = adminlogin.getString("sellerid", "");
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        TextView nodata=findViewById(R.id.nodata);
        ProgressDialog progressDialog=new ProgressDialog(Product_manageproduct.this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("product upload work in process");
        progressDialog.setCancelable(false);
        progressDialog.show();

        database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    arrmainprodlist.clear();
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        Model_Product myprodmodel = dataSnapshot.getValue(Model_Product.class);
                        if (myprodmodel.getSellerid().equals(strsellerid)) {
                            if (myprodmodel.getProduct_status().equals("Active")) {
                                arrmainprodlist.add(myprodmodel);
                            }
                        }
                    }
                    progressDialog.dismiss();
                    product_adapter.notifyDataSetChanged();
                    if (arrmainprodlist.size()==0) {
                        nodata.setVisibility(View.VISIBLE);
                    }
                }
                else {

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}