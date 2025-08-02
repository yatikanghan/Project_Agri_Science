package com.anghan.agrimaster;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Manage_feedback_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_feedback_services);
        CardView managefeedback_clientsfeedback=findViewById(R.id.managefeedback_clientsfeedback);
        managefeedback_clientsfeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_feedback_services.this,Client_Feedback.class);
                startActivity(intent);
            }
        });


        CardView managefeedback_sellerfeedback=findViewById(R.id.managefeedback_sellerfeedback);
        managefeedback_sellerfeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_feedback_services.this,Seller_Feedback.class);
                startActivity(intent);
            }
        });

        CardView manage_feedback_sellersupport=findViewById(R.id.managefeedback_sellersupport);
        manage_feedback_sellersupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_feedback_services.this,Manage_seller_support.class);
                startActivity(intent);
            }
        });
    }
}