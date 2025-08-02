package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Manage_payment_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_payment_services);

        Button btnapplyfilter=findViewById(R.id.btnapplyfilter);
        RadioButton rdoall=findViewById(R.id.allorder);
        RadioButton rdopending=findViewById(R.id.unpaidorder);
        RadioButton rdodelivered=findViewById(R.id.paidorder);

        RecyclerView orderrecycler=findViewById(R.id.paymentrecycler);
        ArrayList<Model_Order> arrlstorder=new ArrayList<>();

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        OrderAdapter orderAdapter=new OrderAdapter(getApplicationContext(),arrlstorder);
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        orderrecycler.setLayoutManager(layoutManager);
        orderrecycler.setAdapter(orderAdapter);


        TextView nodata=findViewById(R.id.nodata);
        ProgressDialog progressDialog=new ProgressDialog(Manage_payment_services.this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("loading...");
        progressDialog.setCancelable(false);
        progressDialog.show();

//    ------------------------- auto fill all -------------------------------------------

        database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrlstorder.clear();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                    if (myorder1.getStatus().equals("Delivered")){
                        arrlstorder.add(myorder1);
                    }
                }
                orderAdapter.notifyDataSetChanged();
                progressDialog.dismiss();
                if (arrlstorder.size()==0) {
                    nodata.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        btnapplyfilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressDialog.show();
                if (rdoall.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                if (myorder1.getStatus().equals("Delivered")){
                                    arrlstorder.add(myorder1);
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
                            progressDialog.dismiss();
                            if (arrlstorder.size()==0) {
                                nodata.setVisibility(View.VISIBLE);
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                if (rdopending.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                if (myorder1.getSellerpaymentstaus().equals("Pending")){
                                    if (myorder1.getStatus().equals("Delivered")){
                                        arrlstorder.add(myorder1);
                                    }
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
                            progressDialog.dismiss();
                            if (arrlstorder.size()==0) {
                                nodata.setVisibility(View.VISIBLE);
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                else if (rdodelivered.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                if (myorder1.getSellerpaymentstaus().equals("Paid")){
                                    if (myorder1.getStatus().equals("Delivered")){
                                        arrlstorder.add(myorder1);
                                    }
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
                            progressDialog.dismiss();
                            if (arrlstorder.size()==0) {
                                nodata.setVisibility(View.VISIBLE);
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
            }
        });
    }
}