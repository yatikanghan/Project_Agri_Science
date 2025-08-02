package com.anghan.agriseller;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class manage_product_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_product_services);
        CardView manageproduct_pendingapproval=findViewById(R.id.manageproduct_pendingapproval);
        manageproduct_pendingapproval.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_product_services.this,Product_pendingapproval.class);
                startActivity(intent);
            }
        });
        CardView manageproduct_deactiveproduct=findViewById(R.id.manageproduct_deactiveproduct);
        manageproduct_deactiveproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_product_services.this,Product_deactiveproduct.class);
                startActivity(intent);
            }
        });
        CardView manageproduct_manageproduct=findViewById(R.id.manageproduct_manageproduct);
        manageproduct_manageproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_product_services.this,Product_manageproduct.class);
                startActivity(intent);
            }
        });
    }
}