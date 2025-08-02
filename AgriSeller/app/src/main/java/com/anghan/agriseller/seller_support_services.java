package com.anghan.agriseller;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class seller_support_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_support_services);

        CardView card_support_reportissue=findViewById(R.id.card_support_reportissue);
        card_support_reportissue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_support_services.this,Report_newissue.class);
                startActivity(intent);
            }
        });

        CardView card_support_muissue=findViewById(R.id.card_feed_viewfeedback);
        card_support_muissue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_support_services.this,seller_managemyissues.class);
                startActivity(intent);
            }
        });
    }
}