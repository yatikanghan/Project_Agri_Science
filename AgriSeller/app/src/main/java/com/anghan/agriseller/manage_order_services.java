package com.anghan.agriseller;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class manage_order_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_order_services);
        CardView card_pending_order=findViewById(R.id.card_pending_order);
        card_pending_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_order_services.this,list_pending_order.class);
                startActivity(intent);
            }
        });

        CardView card_completed_order=findViewById(R.id.card_completed_order);
        card_completed_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_order_services.this,list_completed_order.class);
                startActivity(intent);
            }
        });

        CardView card_cancelled_order=findViewById(R.id.card_cancelled_order);
        card_cancelled_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_order_services.this,list_cancelled_order.class);
                startActivity(intent);
            }
        });

        CardView card_intransist_order=findViewById(R.id.card_intransist_order);
        card_intransist_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(manage_order_services.this,list_transist_order.class);
                startActivity(intent);
            }
        });
    }
}