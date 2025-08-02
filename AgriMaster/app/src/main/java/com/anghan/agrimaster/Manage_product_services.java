package com.anghan.agrimaster;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Manage_product_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_product_services);
        CardView card_product_approveproduct=findViewById(R.id.card_product_approveproduct);
        CardView card_product_manageproduct=findViewById(R.id.card_product_manageproduct);
        CardView card_product_deactiveproduct=findViewById(R.id.card_product_deactiveproduct);
        CardView card_product_managebrand=findViewById(R.id.card_product_managebrand);
        CardView card_product_managecategory=findViewById(R.id.card_product_managecategory);

        card_product_approveproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_product_services.this,approveproduct.class);
                startActivity(intent);
            }
        });
        card_product_deactiveproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_product_services.this,Deactiveproduct.class);
                startActivity(intent);
            }
        });
        card_product_manageproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_product_services.this,ManageActiveProduct.class);
                startActivity(intent);
            }
        });
        card_product_managebrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_product_services.this,manage_brand.class);
                startActivity(intent);
            }
        });
        card_product_managecategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_product_services.this,manage_category.class);
                startActivity(intent);
            }
        });
    }
}