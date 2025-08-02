package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class addproduct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addproduct);
        FirebaseDatabase database=FirebaseDatabase.getInstance();


        Spinner productcategory=findViewById(R.id.spinnerproductcategory);
        ArrayList<String> arrcategory=new ArrayList<>();
        ArrayAdapter categoryspinneradapter=new ArrayAdapter(addproduct.this, android.R.layout.simple_spinner_dropdown_item, arrcategory);
        productcategory.setAdapter(categoryspinneradapter);
        database.getReference().child("Product_Category").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    arrcategory.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                        Model_category mycategorymodel=dataSnapshot.getValue(Model_category.class);
                        arrcategory.add(mycategorymodel.getCategoryname());
                    }
                    categoryspinneradapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        Spinner spinnerproductbrand=findViewById(R.id.spinnerproductbrand);
        ArrayList<String> arrbrand=new ArrayList<>();
        ArrayAdapter brandspinneradapter=new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, arrbrand);
        spinnerproductbrand.setAdapter(brandspinneradapter);
        database.getReference().child("Product_Brand").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrbrand.clear();
                for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_brand mybrandmodel=dataSnapshot.getValue(Model_brand.class);
                    arrbrand.add(mybrandmodel.getBrandname());
                }
                brandspinneradapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

}