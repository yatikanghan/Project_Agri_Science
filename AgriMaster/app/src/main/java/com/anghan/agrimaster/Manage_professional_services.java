package com.anghan.agrimaster;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Manage_professional_services extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_professional_services);
        CardView card_add_professional=findViewById(R.id.add_professional_card);
        CardView card_manage_proffessional=findViewById(R.id.card_manage_proffessional);
        card_add_professional.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_professional_services.this,Add_Professional.class);
                startActivity(intent);
            }
        });
        card_manage_proffessional.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Manage_professional_services.this,ManageProfessional.class);
                startActivity(intent);
            }
        });


    }
}