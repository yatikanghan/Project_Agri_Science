package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TableLayout;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;              

public class Manage_order_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_order_services);

        Button btnapplyfilter=findViewById(R.id.btnapplyfilter);
        RadioButton rdoall=findViewById(R.id.rdoallorder);
        RadioButton rdopending=findViewById(R.id.rdopendingorder);
        RadioButton rdodelivered=findViewById(R.id.rdodeliveredorder);
        RadioButton rdointransist=findViewById(R.id.rdointransistorder);
        RadioButton rdocancelled=findViewById(R.id.rdocancelledorder);

        RecyclerView orderrecycler=findViewById(R.id.orderrecycler);
        ArrayList<Model_Order> arrlstorder=new ArrayList<>();

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        OrderAdapter orderAdapter=new OrderAdapter(getApplicationContext(),arrlstorder);
        LinearLayoutManager layoutManager=new LinearLayoutManager(this);
        layoutManager.getReverseLayout();
        orderrecycler.setLayoutManager(layoutManager);
        orderrecycler.setAdapter(orderAdapter);


        CardView dropdownmenufilter=findViewById(R.id.dropdownmenufilter);
        TableLayout filtermenu=findViewById(R.id.filterbar);
        dropdownmenufilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (filtermenu.getVisibility()==View.VISIBLE){
                    filtermenu.setVisibility(View.GONE);
                }
                else{
                    filtermenu.setVisibility(View.VISIBLE);
                }
            }
        });

//    ------------------------- auto fill all -------------------------------------------

        database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrlstorder.clear();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                    arrlstorder.add(myorder1);
                }
                orderAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        btnapplyfilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                filtermenu.setVisibility(View.GONE);
                if (rdoall.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                arrlstorder.add(myorder1);
                            }
                            orderAdapter.notifyDataSetChanged();
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                else if (rdopending.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                if (myorder1.getStatus().equals("Pending")){
                                    arrlstorder.add(myorder1);
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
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
                                if (myorder1.getStatus().equals("Delivered")){
                                    arrlstorder.add(myorder1);
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

                }
                else if (rdointransist.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                if (myorder1.getStatus().equals("In Transist")){
                                    arrlstorder.add(myorder1);
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

                }
                else if (rdocancelled.isChecked()){

                    orderrecycler.removeAllViews();
                    database.getReference().child("Orders").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            arrlstorder.clear();
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Order myorder1=dataSnapshot.getValue(Model_Order.class);
                                if (myorder1.getStatus().equals("Cancelled")){
                                    arrlstorder.add(myorder1);
                                }
                            }
                            orderAdapter.notifyDataSetChanged();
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