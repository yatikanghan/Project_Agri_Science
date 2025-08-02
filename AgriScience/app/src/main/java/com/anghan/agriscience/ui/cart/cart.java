package com.anghan.agriscience.ui.cart;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.anghan.agriscience.Cart_Adapter;
import com.anghan.agriscience.Model_Cart;
import com.anghan.agriscience.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class cart extends Fragment {

    public cart() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_cart, container, false);

        RecyclerView recyclerproductapproval=view.findViewById(R.id.recyclerproductmanage);
        TextView nodatayet=view.findViewById(R.id.nodatayet);
        ArrayList<Model_Cart> arrmainprodlist=new ArrayList<>();
        Cart_Adapter product_adapter=new Cart_Adapter(arrmainprodlist,getContext());
        LinearLayoutManager layoutManager=new LinearLayoutManager(getContext());
        layoutManager.setReverseLayout(true);
        recyclerproductapproval.setLayoutManager(layoutManager);
        recyclerproductapproval.setAdapter(product_adapter);
        nodatayet.setVisibility(View.GONE);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        if(mAuth.getCurrentUser()==null){

        }
        else {
            database.getReference().child("Cartorder").child(mAuth.getUid()).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        arrmainprodlist.clear();
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            Model_Cart mycart = dataSnapshot.getValue(Model_Cart.class);
                            arrmainprodlist.add(mycart);


                        }
                        product_adapter.notifyDataSetChanged();
                    } else {
                        nodatayet.setVisibility(View.VISIBLE);
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
        }
        product_adapter.notifyDataSetChanged();
        return view;
    }
}