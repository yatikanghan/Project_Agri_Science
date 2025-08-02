package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class seller_request extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_request);
        ArrayList<Model_registerseller> modelRegistersellerArrayList=new ArrayList<>();
        RecyclerView seller_request_recycler=findViewById(R.id.seller_request_recycler);
        Seller_Request_Adapter seller_request_adapter=new Seller_Request_Adapter(modelRegistersellerArrayList,getApplicationContext(),"Sellerrequest");
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        seller_request_recycler.setLayoutManager(layoutManager);
        seller_request_recycler.setAdapter(seller_request_adapter);
        TextView txtdatanotavailable=findViewById(R.id.txtdatanotavailable);
        ShimmerFrameLayout seller_request_shimmerview=findViewById(R.id.seller_request_shimmerview);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Seller_Approval_Request").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    modelRegistersellerArrayList.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                        txtdatanotavailable.setVisibility(View.INVISIBLE);
                        Model_registerseller mmodel_regseller=dataSnapshot.getValue(Model_registerseller.class);
                        if (mmodel_regseller.getSeller_status().equals("Pending")){
                            modelRegistersellerArrayList.add(mmodel_regseller);
                        }
                    }
                    seller_request_shimmerview.setVisibility(View.INVISIBLE);
                    seller_request_adapter.notifyDataSetChanged();
                }
                else {
                    txtdatanotavailable.setVisibility(View.VISIBLE);
                    txtdatanotavailable.setText("Data Not Available");
                }
                if (modelRegistersellerArrayList.size()==0){
                    txtdatanotavailable.setVisibility(View.VISIBLE);
                    txtdatanotavailable.setText("Data Not Available");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}