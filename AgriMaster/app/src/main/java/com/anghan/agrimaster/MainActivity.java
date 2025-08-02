package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Date;

public class MainActivity extends AppCompatActivity {
    private boolean doubleBackToExitPressedOnce = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        this.doubleBackToExitPressedOnce = false;

//        -----------------------------  initial id of all card  ------------------------------------
        CardView card_managepost=findViewById(R.id.card_main_post);
        CardView card_manageproduct=findViewById(R.id.card_main_product);
        CardView card_manageorder=findViewById(R.id.card_main_order);
        CardView card_manageseller=findViewById(R.id.card_main_seller);
        CardView card_manageprofessional=findViewById(R.id.card_main_professional);
        CardView card_managepayment=findViewById(R.id.card_main_payment);
        CardView card_manageclient=findViewById(R.id.card_main_clients);
        CardView card_feedback=findViewById(R.id.card_main_feedback);
        CardView card_manageadmin=findViewById(R.id.card_main_admin);
        CardView card_logout=findViewById(R.id.card_main_logout);


//================================================ main click =============================================================

//        ----------------------------------------------  post ------------------------------------------------
        card_managepost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_post_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  product ------------------------------------------------
        card_manageproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_product_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  order ------------------------------------------------
        card_manageorder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_order_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  seller ------------------------------------------------
        card_manageseller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_seller_services.class);
                startActivity(intent);
            }
        });

//        ----------------------------------------------  professional ------------------------------------------------
        card_manageprofessional.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_professional_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  payment ------------------------------------------------
        card_managepayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_payment_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  client ------------------------------------------------
        card_manageclient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_client_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  feedback ------------------------------------------------
        card_feedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_feedback_services.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  admin ------------------------------------------------
        card_manageadmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_administration_services.class);
                startActivity(intent);
            }
        });


        CardView manage_feedback_sellersupport=findViewById(R.id.managefeedback_sellersupport);
        manage_feedback_sellersupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,Manage_seller_support.class);
                startActivity(intent);
            }
        });
//        ----------------------------------------------  logout ------------------------------------------------
        card_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder alertDialog=new AlertDialog.Builder(MainActivity.this);
                alertDialog.setTitle("Logout");
                alertDialog.setMessage("are you sure");
                alertDialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        SharedPreferences sharedPreferences = getSharedPreferences("agriscience_admin",MODE_PRIVATE);
                        SharedPreferences.Editor agriscience_admin = sharedPreferences.edit();
                        agriscience_admin.putString("adminusername", "");
                        agriscience_admin.putString("adminpassword","");
                        agriscience_admin.commit();
                        Intent intent=new Intent(MainActivity.this,admin_signin.class);
                        startActivity(intent);
                        finish();
                    }
                });
                alertDialog.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                });
                alertDialog.setCancelable(true);

                AlertDialog logoutdialog= alertDialog.create();
                logoutdialog.show();


            }
        });

//==========================================================================================================================












    }
    @Override
    public void onBackPressed() {
        if (doubleBackToExitPressedOnce) {
            super.onBackPressed();
            return;
        }
        this.doubleBackToExitPressedOnce = true;
        Toast.makeText(this, "double pressed to exit", Toast.LENGTH_SHORT).show();
    }
}