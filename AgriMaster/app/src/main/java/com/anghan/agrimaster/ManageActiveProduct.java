package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ManageActiveProduct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_active_product);
        RecyclerView productapproverecycler=findViewById(R.id.productactiverecycler);
        ArrayList<Model_Product> arrmainprodlist=new ArrayList<>();
        Product_Adapter product_adapter=new Product_Adapter(arrmainprodlist,getApplicationContext(),"ApprovalProduct");
        productapproverecycler.setLayoutManager(new LinearLayoutManager(ManageActiveProduct.this));
        productapproverecycler.setAdapter(product_adapter);

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrmainprodlist.clear();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_Product myprodmodel=dataSnapshot.getValue(Model_Product.class);

                    if (myprodmodel.getProduct_status().equals("Active")) {
                        arrmainprodlist.add(myprodmodel);
                    }

                }
                product_adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}