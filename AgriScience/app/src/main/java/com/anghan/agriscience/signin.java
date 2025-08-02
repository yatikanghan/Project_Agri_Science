package com.anghan.agriscience;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.provider.SyncStateContract;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.FirebaseDatabase;

public class signin extends AppCompatActivity {
    BeginSignInRequest signInRequest;
    private static final int REQ_ONE_TAP = 2;  // Can be any integer unique to the Activity.
    private boolean showOneTapUI = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);
        getSupportActionBar().hide();

//        ----------------------------------------------- login to register ------------------------------------------
        TextView btndonthaveanaccount=findViewById(R.id.btndonthaveanaccount);
        btndonthaveanaccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(signin.this,signup.class);
                startActivity(intent);
            }
        });

//        ----------------------------------------------- login btn ------------------------------------------
        Button btnsignin=findViewById(R.id.btnsignin);

        Dialog progressDialog= new Dialog(this);
        progressDialog.setContentView(R.layout.activity_process_dialog);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        TextView txterrusername=findViewById(R.id.txt_err_username);
        TextView txterrpassword=findViewById(R.id.txt_err_password);

        EditText txtusername=findViewById(R.id.txtusername);
        EditText txtpassword=findViewById(R.id.txtpassword);
        btnsignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String strusername = txtusername.getText().toString();
                String strpassword = txtpassword.getText().toString();
                if ((strusername.equals("")) || (strpassword.equals(""))) {
                    if (strusername.equals("")) {
                        txterrusername.setVisibility(View.VISIBLE);
                    } else {
                        txterrusername.setVisibility(View.INVISIBLE);
                    }
                    if (strpassword.equals("")) {
                        txterrpassword.setVisibility(View.VISIBLE);
                    } else {
                        txterrpassword.setVisibility(View.INVISIBLE);
                    }

                } else {
                    progressDialog.show();
                    txterrusername.setVisibility(View.INVISIBLE);
                    txterrpassword.setVisibility(View.INVISIBLE);

                    mAuth.signInWithEmailAndPassword(strusername,strpassword).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if(task.isSuccessful()){
                                progressDialog.dismiss();
                                txterrusername.setVisibility(View.INVISIBLE);
                                txterrpassword.setVisibility(View.INVISIBLE);
                                Intent intent=new Intent(signin.this,MainActivity.class);
                                startActivity(intent);
                                finish();
                            }
                            else {
                                progressDialog.dismiss();
                                txterrusername.setVisibility(View.VISIBLE);
                                txterrpassword.setVisibility(View.VISIBLE);

                            }
                        }
                    });

                }
//
            }
        });



//        ---------------------------------- google signin ---------------------------------------
        TextView btnforgotpassword=findViewById(R.id.btnforgotpassword);
        btnforgotpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(signin.this,forgot_password.class);
                startActivity(intent);
            }
        });

        ConstraintLayout googlesignin=findViewById(R.id.googlesignin);
        googlesignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(signin.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        });



    }


}