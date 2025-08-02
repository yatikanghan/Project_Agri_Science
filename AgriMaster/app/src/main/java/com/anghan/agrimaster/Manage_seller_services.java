package com.anghan.agrimaster;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Manage_seller_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_seller_services);
        CardView card_seller_request=findViewById(R.id.card_seller_request);
        CardView card_manage_seller=findViewById(R.id.card_manage_seller);

        card_seller_request.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_seller_services.this,seller_request.class);
                startActivity(intent);
            }
        });
        card_manage_seller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_seller_services.this,Seller_manageseller.class);
                startActivity(intent);
            }
        });


    }
}