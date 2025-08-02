package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class approveproduct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_approveproduct);


        RecyclerView productapproverecycler=findViewById(R.id.productapproverecycler);
        TextView txtdatanotavailable=findViewById(R.id.txtdatanotavailable);
        ArrayList<Model_Product> arrmainprodlist=new ArrayList<>();
        Product_Adapter product_adapter=new Product_Adapter(arrmainprodlist,getApplicationContext(),"ApprovalProduct");
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        productapproverecycler.setLayoutManager(layoutManager);
        productapproverecycler.setAdapter(product_adapter);

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrmainprodlist.clear();

                txtdatanotavailable.setVisibility(View.GONE);
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_Product myprodmodel=dataSnapshot.getValue(Model_Product.class);

                        if (myprodmodel.getProduct_status().equals("Pending for Approval")) {
                            arrmainprodlist.add(myprodmodel);
                        }

                }
                if (arrmainprodlist.size()==0){
                    txtdatanotavailable.setVisibility(View.VISIBLE);
                }
                product_adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
}