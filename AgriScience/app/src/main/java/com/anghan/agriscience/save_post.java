package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class save_post extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_save_post);
        ArrayList<Model_post> arrmodelpost=new ArrayList<>();
        RecyclerView postrecyclerview=findViewById(R.id.news_recyclerview);

        ShimmerFrameLayout shimmerFrameLayout=findViewById(R.id.shimmerlayout);
        shimmerFrameLayout.startShimmer();

        post_Adapter postAdapter=new post_Adapter(arrmodelpost,getApplicationContext(),save_post.this);
        postrecyclerview.setLayoutManager(new LinearLayoutManager(getApplicationContext()));

        postrecyclerview.setAdapter(postAdapter);

        FirebaseAuth mAuth=FirebaseAuth.getInstance();

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Posts").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrmodelpost.clear();
                for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_post mymodelpost=dataSnapshot.getValue(Model_post.class);
                    try {
                        database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postsave").child(mAuth.getUid()).addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if (snapshot.exists()){
                                    if (mymodelpost.getPoststatus().equalsIgnoreCase("Active")){
                                        arrmodelpost.add(mymodelpost);
                                    }
                                }
                                else {

                                    
                                }
                                shimmerFrameLayout.stopShimmer();
                                shimmerFrameLayout.setVisibility(View.GONE);
                                postrecyclerview.setVisibility(View.VISIBLE);
                            }
                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                    }
                    catch (Exception e){
                        Toast.makeText(save_post.this, "wrong", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getApplicationContext(), "Please check your connection", Toast.LENGTH_SHORT).show();
            }
        });



    }
}