package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Home_Page extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
//        =================================== product =======================================================
        CardView card_main_selleraddproduct=findViewById(R.id.card_main_addproduct);
        card_main_selleraddproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
                String strsellerid = adminlogin.getString("sellerid", "");

                database.getReference().child("Sellers").child(strsellerid).child("seller_status").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        String strsstatus=snapshot.getValue(String.class);

                        if (strsstatus.equals("Approved")){

                            Intent intent=new Intent(Home_Page.this,Add_Product.class);
                            startActivity(intent);
                        }
                        else {
                            Intent intent=new Intent(Home_Page.this,suspended_page.class);
                            startActivity(intent);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }
        });

        CardView card_main_product=findViewById(R.id.card_main_product);
        card_main_product.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Home_Page.this,manage_product_services.class);
                startActivity(intent);
            }
        });

        CardView card_main_order=findViewById(R.id.card_main_order);
        card_main_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Home_Page.this,manage_order_services.class);
                startActivity(intent);
            }
        });

//        =================================== profile =======================================================
        CardView card_main_sellerprofile=findViewById(R.id.card_main_seller);
        card_main_sellerprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Home_Page.this,seller_profile_manage.class);
                startActivity(intent);
            }
        });


//        =================================== seller support =======================================================
        CardView card_main_sellersupport=findViewById(R.id.card_main_support);
        card_main_sellersupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Home_Page.this,seller_support_services.class);
                startActivity(intent);
            }
        });

        
        
//        =================================== feedback =======================================================
        CardView card_main_payment=findViewById(R.id.card_main_payment);
        card_main_payment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Home_Page.this,Manage_payment_services.class);
                startActivity(intent);
            }
        });

//        =================================== payment =======================================================
        CardView card_main_feedback=findViewById(R.id.card_main_feedback);
        card_main_feedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Home_Page.this,seller_feedback_services.class);
                startActivity(intent);
            }
        });


//        =================================== logout =======================================================
        CardView card_main_logout=findViewById(R.id.card_main_logout);
        card_main_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(Home_Page.this);
                builder.setTitle("Logout");
                builder.setMessage("Are you Sure");
                builder.setCancelable(true);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        SharedPreferences sharedPreferences = getSharedPreferences("agriscience_seller",MODE_PRIVATE);
                        SharedPreferences.Editor agriscience_admin = sharedPreferences.edit();
                        agriscience_admin.putString("sellerusername", "");
                        agriscience_admin.putString("sellerpassword","");
                        agriscience_admin.putString("sellerid","");
                        agriscience_admin.commit();
                        Intent intent=new Intent(Home_Page.this,seller_login.class);
                        startActivity(intent);
                        finish();
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog alertDialog= builder.create();
                alertDialog.show();
            }
        });
    }
}