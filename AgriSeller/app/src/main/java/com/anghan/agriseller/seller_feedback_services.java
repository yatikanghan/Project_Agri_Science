package com.anghan.agriseller;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class seller_feedback_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_feedback_services);
        CardView card_feed_viewfeedback=findViewById(R.id.card_feed_viewfeedback);
        CardView card_feed_givefeedback=findViewById(R.id.card_feed_givefeedback);

        card_feed_viewfeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_feedback_services.this,seller_viewotherfeedback.class);
                startActivity(intent);
            }
        });
        card_feed_givefeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_feedback_services.this,Seller_Feedback.class);
                startActivity(intent);
            }
        });
    }
}