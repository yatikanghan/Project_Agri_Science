package com.anghan.agriscience.ui.support;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.anghan.agriscience.Model_Proffessional;
import com.anghan.agriscience.Proffesional_Adapter;
import com.anghan.agriscience.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class support extends Fragment {

    public support() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_support, container, false);
        ArrayList<Model_Proffessional> arrlistproffessional=new ArrayList<>();
        RecyclerView profrecycler=view.findViewById(R.id.proffessional_manage_recycler);
        Proffesional_Adapter proffesional_adapter=new Proffesional_Adapter(arrlistproffessional,view.getContext());
        profrecycler.setLayoutManager(new LinearLayoutManager(view.getContext()));
        profrecycler.setAdapter(proffesional_adapter);
        TextView txtdatanotavailable=view.findViewById(R.id.txtdatanotavailable);
        txtdatanotavailable.setVisibility(View.INVISIBLE);
        ShimmerFrameLayout seller_request_shimmerview=view.findViewById(R.id.seller_request_shimmerview);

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

        return view;
    }
}