package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Manage_administration_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_administration_services);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        ShimmerFrameLayout shimmeruserlayout=findViewById(R.id.shimmeruserlayout);
        shimmeruserlayout.startShimmer();
        RecyclerView adminrecyclerview=findViewById(R.id.adminrecyclerview);
        ArrayList<Model_admin> arradminlist =new ArrayList<>();
        adminrecyclerview.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        Admin_adapter admin_adapter=new Admin_adapter(arradminlist,getApplicationContext());
        adminrecyclerview.setAdapter(admin_adapter);

        database.getReference().child("admin").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                shimmeruserlayout.stopShimmer();
                shimmeruserlayout.setVisibility(View.GONE);
                arradminlist.clear();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_admin myadminmodel=dataSnapshot.getValue(Model_admin.class);
                    if (myadminmodel.getAdminemailid().equals("admin@gmail.com")){
                        continue;
                    }
                    else {
                        arradminlist.add(myadminmodel);
                    }
                }
                admin_adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        ImageView btnaddadmin=findViewById(R.id.btnaddadmin);
        btnaddadmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_administration_services.this,add_administration.class);
                startActivity(intent);
            }
        });




    }
}