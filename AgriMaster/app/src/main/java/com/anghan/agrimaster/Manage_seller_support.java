package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Manage_seller_support extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_seller_support);
        ShimmerFrameLayout issue_shimmer=findViewById(R.id.issue_shimmer);
        issue_shimmer.startShimmer();
        RecyclerView myissuerecycler=findViewById(R.id.myissuerecycler);
        ArrayList<Model_sellersupport> arrsupportlist=new ArrayList<>();
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        myissuerecycler.setLayoutManager(layoutManager);
        Issue_Adapter issue_adapter=new Issue_Adapter(arrsupportlist,getApplicationContext());
        myissuerecycler.setAdapter(issue_adapter);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Seller_Support").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                issue_shimmer.stopShimmer();
                issue_shimmer.setVisibility(View.GONE);
                myissuerecycler.setVisibility(View.VISIBLE);
                arrsupportlist.clear();
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_sellersupport mymodel=dataSnapshot.getValue(Model_sellersupport.class);

                        arrsupportlist.add(mymodel);
                }
                issue_adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}