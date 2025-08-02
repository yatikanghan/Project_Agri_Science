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

public class list_completed_order extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_completed_order);
        RecyclerView orderrecycler=findViewById(R.id.orderrecycler);
        ArrayList<Model_Order> listorder=new ArrayList<>();
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        orderrecycler.setLayoutManager(layoutManager);
        OrderAdapter orderAdapter=new OrderAdapter(getApplicationContext(),listorder);
        orderrecycler.setAdapter(orderAdapter);
        TextView nodata=findViewById(R.id.nodata);
        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String strsellerid = adminlogin.getString("sellerid", "");


        ProgressDialog progressDialog=new ProgressDialog(list_completed_order.this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("loading...");
        progressDialog.setCancelable(false);
        progressDialog.show();


        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                progressDialog.dismiss();
                if (snapshot.exists()) {
                    listorder.clear();
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        Model_Order myorder1 = dataSnapshot.getValue(Model_Order.class);
                        if (myorder1.getSellerid().equals(strsellerid)) {
                            if (myorder1.getStatus().equals("Delivered")) {
                                listorder.add(myorder1);
                            }
                        }
                    }
                    nodata.setVisibility(View.INVISIBLE);
                    orderAdapter.notifyDataSetChanged();
                }
                else {
                    nodata.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}