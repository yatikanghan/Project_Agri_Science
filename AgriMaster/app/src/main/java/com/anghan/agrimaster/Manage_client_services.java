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

public class Manage_client_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_client_services);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        ShimmerFrameLayout shimmeruserlayout=findViewById(R.id.shimmeruserlayout);
        shimmeruserlayout.startShimmer();
        TextView err_datanotavailable=findViewById(R.id.err_datanotavailable);
        RecyclerView userrecyclerview=findViewById(R.id.userrecyclerview);
        ArrayList<Model_User> arruserlist=new ArrayList<>();
        userrecyclerview.setLayoutManager(new LinearLayoutManager(Manage_client_services.this));
        User_Adapter useradapter=new User_Adapter(arruserlist,getApplicationContext());
        userrecyclerview.setAdapter(useradapter);

        database.getReference().child("Users").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                shimmeruserlayout.stopShimmer();
                shimmeruserlayout.setVisibility(View.INVISIBLE);
                shimmeruserlayout.setVisibility(View.GONE);
                if (snapshot.exists()){
                    err_datanotavailable.setVisibility(View.INVISIBLE);
                    arruserlist.clear();
                    for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                        Model_User myusermodel=dataSnapshot.getValue(Model_User.class);
                        arruserlist.add(myusermodel);
                    }
                    useradapter.notifyDataSetChanged();
                }
                else {
                    err_datanotavailable.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}