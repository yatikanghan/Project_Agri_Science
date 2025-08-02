package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class yourorder extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yourorder);
        RecyclerView orderrecycler=findViewById(R.id.orderrecycler);
        ArrayList<Model_Order> listorder=new ArrayList<>();
        LinearLayoutManager layoutManager=new LinearLayoutManager(this);
        layoutManager.setReverseLayout(true);
        orderrecycler.setLayoutManager(layoutManager);
        OrderAdapter orderAdapter=new OrderAdapter(getApplicationContext(),listorder);
        orderrecycler.setAdapter(orderAdapter);

        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please Wait...");
        progressDialog.setMessage("loading...");
        progressDialog.setCancelable(true);
        progressDialog.show();


        TextView nodata=findViewById(R.id.nodata);

        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                listorder.clear();
                progressDialog.dismiss();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                    if((myorder1.getUserid().equals(mAuth.getUid().toString()))){
                            listorder.add(myorder1);
                    }
                }
                orderAdapter.notifyDataSetChanged();
                if (listorder.size()==0){
                    nodata.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }

        });
    }
}