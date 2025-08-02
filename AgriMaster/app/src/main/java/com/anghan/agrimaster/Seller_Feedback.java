package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Seller_Feedback extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_feedback);
        ShimmerFrameLayout feedshimmer=findViewById(R.id.feedshimmer);
        feedshimmer.startShimmer();

        ArrayList<Model_Feedback> arrmodelfeedlist=new ArrayList<>();
        RecyclerView feedbackrecycler=findViewById(R.id.feedbackrecycler);
        LinearLayoutManager layoutManager=new LinearLayoutManager(getApplicationContext());
        layoutManager.setReverseLayout(true);
        feedbackrecycler.setLayoutManager(layoutManager);
        Feedback_Adapter feedback_adapter=new Feedback_Adapter(arrmodelfeedlist,getApplicationContext(),"sellers",this);
        feedbackrecycler.setAdapter(feedback_adapter);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Seller_Feedback").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                feedshimmer.stopShimmer();
                feedshimmer.setVisibility(View.GONE);
                feedbackrecycler.setVisibility(View.VISIBLE);
                arrmodelfeedlist.clear();
                for (DataSnapshot dataSnapshot: snapshot.getChildren()){
                    Model_Feedback myfeedback=dataSnapshot.getValue(Model_Feedback.class);
                    arrmodelfeedlist.add(myfeedback);
                }
                feedback_adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}