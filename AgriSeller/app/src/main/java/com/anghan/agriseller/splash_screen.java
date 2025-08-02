package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class splash_screen extends AppCompatActivity {
    Boolean sellerautologin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        sellerautologin=false;
        FirebaseDatabase database = FirebaseDatabase.getInstance();

        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        
        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String autoadminusername = adminlogin.getString("sellerusername", "");
        String autoadminpassword = adminlogin.getString("sellerpassword", "");
        database.getReference().child("Sellers").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {

                    Model_registerseller mmodel_registerseller = dataSnapshot.getValue(Model_registerseller.class);
                    if (autoadminusername.equals(mmodel_registerseller.getSelleremailaddress()) && autoadminpassword.equals(mmodel_registerseller.getSellerpassword())) {
                        sellerautologin = true;
                            break;
                    } else {
                        sellerautologin = false;
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (sellerautologin) {
                    Intent intent = new Intent(splash_screen.this, Home_Page.class);
                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(splash_screen.this, seller_intropage.class);
                    startActivity(intent);
                    finish();
                }
            }
        }, 3000);
    }
}