package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ManageProfessional extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_professional);
        
        ArrayList<Model_Proffessional> arrlistproffessional=new ArrayList<>();
        RecyclerView profrecycler=findViewById(R.id.proffessional_manage_recycler);
        Proffesional_Adapter proffesional_adapter=new Proffesional_Adapter(arrlistproffessional,getApplicationContext());
        profrecycler.setLayoutManager(new LinearLayoutManager(this));
        profrecycler.setAdapter(proffesional_adapter);
        TextView txtdatanotavailable=findViewById(R.id.txtdatanotavailable);
        txtdatanotavailable.setVisibility(View.INVISIBLE);
        ShimmerFrameLayout seller_request_shimmerview=findViewById(R.id.seller_request_shimmerview);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Proffessionals").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    arrlistproffessional.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                        txtdatanotavailable.setVisibility(View.INVISIBLE);
                        Model_Proffessional mmodel_regseller=dataSnapshot.getValue(Model_Proffessional.class);

                        arrlistproffessional.add(mmodel_regseller);
                        profrecycler.setVisibility(View.VISIBLE);
                    }
                    proffesional_adapter.notifyDataSetChanged();
                    seller_request_shimmerview.setVisibility(View.INVISIBLE);
                    proffesional_adapter.notifyDataSetChanged();
                }
                else {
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