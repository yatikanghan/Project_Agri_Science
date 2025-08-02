package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class splash_screen extends AppCompatActivity {
    Boolean adminautologin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        adminautologin=false;

//        {Model_admin admin=new Model_admin("admin","admin","admin","admin");
//        database.getReference().child("admin").child("012002557412385").setValue(admin).addOnSuccessListener(new OnSuccessListener<Void>() {
//            @Override
//            public void onSuccess(Void unused) {
//
//            }
//        });

//        Model_Order myorder=new Model_Order("200201050004","nkpM1blZPjZq9H1WaFo2TzXyeoA3","seller_1673280793445","product1673680281196","1","620","101 shanti niketan soc","dabholi road","Surat","Gujarat","395004","20-jan-2023","Pending","COD","10020004456","Pending");
//        database.getReference().child("Orders").child("200201050004").setValue(myorder).addOnSuccessListener(new OnSuccessListener<Void>() {
//            @Override
//            public void onSuccess(Void unused) {
//
//            }7\7]\=-06543`
//        });


//        ------------------------------------ alredy login -------------------------------------------

        SharedPreferences adminlogin = getSharedPreferences("agriscience_admin", MODE_PRIVATE);
        String autoadminusername=adminlogin.getString("adminusername","");
        String autoadminpassword=adminlogin.getString("adminpassword","");
        database.getReference().child("admin").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot:snapshot.getChildren()){

                    Model_admin modelAdmin=dataSnapshot.getValue(Model_admin.class);
                    if(autoadminusername.equals(modelAdmin.getAdminemailid()) && autoadminpassword.equals(modelAdmin.getAdminpassword())){
                        adminautologin=true;
                        break;
                    }
                    else {
                        adminautologin=false;
                    }
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if(adminautologin){
                    Intent intent=new Intent(splash_screen.this,MainActivity.class);
                    startActivity(intent);
                    finish();
                }
                else {
                    Intent intent=new Intent(splash_screen.this,admin_signin.class);
                    startActivity(intent);
                    finish();
                }
            }
        },3000);



    }
}