package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class manage_post extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_post);

        ArrayList<Model_post> arrmodelpost=new ArrayList<>();
        RecyclerView postrecyclerview=findViewById(R.id.news_recyclerview);

        ShimmerFrameLayout shimmerFrameLayout=findViewById(R.id.shimmerlayout);
        shimmerFrameLayout.startShimmer();
        post_Adapter postAdapter=new post_Adapter(arrmodelpost,getApplicationContext(),manage_post.this);
        postrecyclerview.setLayoutManager(new LinearLayoutManager(getApplicationContext()));

        postrecyclerview.setAdapter(postAdapter);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Posts").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                arrmodelpost.clear();
                for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_post model_post=dataSnapshot.getValue(Model_post.class);
                    arrmodelpost.add(model_post);
                }
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(View.GONE);
                postrecyclerview.setVisibility(View.VISIBLE);
                postAdapter.notifyDataSetChanged();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(manage_post.this, "err", Toast.LENGTH_SHORT).show();
            }
        });
    }
}