package com.anghan.agrimaster;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Manage_post_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_post_services);

        CardView card_postservice_addpost=findViewById(R.id.card_postservice_addpost);
        CardView card_postservice_managepost=findViewById(R.id.card_postservice_managepost);
        card_postservice_addpost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_post_services.this,addpost.class);
                startActivity(intent);
            }
        });
        card_postservice_managepost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_post_services.this,manage_post.class);
                startActivity(intent);
            }
        });

    }
}