package com.anghan.agriscience.ui.shop;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.anghan.agriscience.Model_product;
import com.anghan.agriscience.R;
import com.anghan.agriscience.product_Adapter;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class shop extends Fragment {
    public shop() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_shop, container, false);

        ImageSlider imageSlider=view.findViewById(R.id.shop_image_slider);
        ArrayList<SlideModel> sliderimageurl=new ArrayList<>();
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/1595104/pexels-photo-1595104.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/1719669/pexels-photo-1719669.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/2804327/pexels-photo-2804327.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/533848/pexels-photo-533848.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/2691961/pexels-photo-2691961.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/721999/pexels-photo-721999.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/2131784/pexels-photo-2131784.jpeg?auto=compress&cs=tinysrgb&w=600",null));
        sliderimageurl.add(new SlideModel("https://images.pexels.com/photos/325944/pexels-photo-325944.jpeg?auto=compress&cs=tinysrgb&w=600",null));



        imageSlider.setImageList(sliderimageurl);

//--------------------------------------------- shop product recycler ----------------------------

        ArrayList<Model_product> mainproductlist=new ArrayList<>();

        RecyclerView product_recycler=view.findViewById(R.id.product_recycler_view);
        product_Adapter productAdapter=new product_Adapter(mainproductlist,getContext());

        product_recycler.setLayoutManager(new GridLayoutManager(getContext(),2));
        product_recycler.setAdapter(productAdapter);
        TextView nodata=view.findViewById(R.id.nodata);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    mainproductlist.clear();
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        Model_product myproduct = dataSnapshot.getValue(Model_product.class);
                        if (myproduct.getProduct_status().equals("Active")) {
                            mainproductlist.add(myproduct);
                        }
                    }
                    productAdapter.notifyDataSetChanged();
                    nodata.setVisibility(View.INVISIBLE);
                }
                else {

                    nodata.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        return view;
    }
}