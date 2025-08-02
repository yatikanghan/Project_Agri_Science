package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

import java.util.regex.Pattern;

public class signup extends AppCompatActivity {
    Pattern val_isemailreg = Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");


    TextView txterrname;
    TextView txterrmobile;
    TextView txterrusername;
    TextView txterrpassword;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        getSupportActionBar().hide();

//        -------------------------------------------- find view by id ----------------------------
        Button btnsignup=findViewById(R.id.btnsignup);

         txterrname=findViewById(R.id.txt_err_name);
         txterrmobile=findViewById(R.id.txt_err_mobile);
         txterrusername=findViewById(R.id.txt_err_username);
         txterrpassword=findViewById(R.id.txt_err_password);

        EditText txtname=findViewById(R.id.txtclientname);
        EditText txtmobile=findViewById(R.id.txtmobilenumber);
        EditText txtusername=findViewById(R.id.txtusername);
        EditText txtpassword=findViewById(R.id.txtpassword);




//        -------------------------------------------- signup ----------------------------

        Dialog progressDialog= new Dialog(this);
        progressDialog.setContentView(R.layout.activity_process_dialog);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        btnsignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String strcname=txtname.getText().toString();
                String strmobile=txtmobile.getText().toString();
                String strusername=txtusername.getText().toString();
                String strpassword=txtpassword.getText().toString();

                if(checkdata(strcname,strmobile,strusername,strpassword)) {
                    progressDialog.show();
                    txterrname.setVisibility(View.INVISIBLE);
                    txterrmobile.setVisibility(View.INVISIBLE);
                    txterrusername.setVisibility(View.INVISIBLE);
                    txterrpassword.setVisibility(View.INVISIBLE);



                    mAuth.createUserWithEmailAndPassword(strusername,strpassword).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if(task.isSuccessful()){
                                Model_User model_user=new Model_User(mAuth.getUid().toString(),strcname,strmobile,strusername,strpassword);
                                database.getReference().child("Users").child(mAuth.getUid().toString()).setValue(model_user).addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        if(task.isSuccessful()){
                                            progressDialog.dismiss();
                                            Intent intent=new Intent(signup.this,MainActivity.class);
                                            startActivity(intent);

                                            Toast.makeText(signup.this, "registered sucessfully", Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                        else{
                                            progressDialog.dismiss();
                                            Toast.makeText(signup.this, "err", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });
                            }
                            else{
                                progressDialog.dismiss();
                                Toast.makeText(signup.this, "Check Your Internet Connection ", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


                }

            }
        });



//        -------------------------------------------- have an accout login page ----------------------------
        TextView btnihaveanaccount=findViewById(R.id.btnihaveanaccount);
        btnihaveanaccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(signup.this,signin.class);
                startActivity(intent);
            }
        });
    }

    private boolean checkdata(String strcname, String strmobile, String strusername, String strpassword) {
        boolean isvalid=true;
        if (strcname.length()<2){
            txterrname.setVisibility(View.VISIBLE);
            isvalid= false;
        }else {
            txterrname.setVisibility(View.INVISIBLE);
        }
        if (strmobile.length()!=10){
            txterrmobile.setVisibility(View.VISIBLE);
            isvalid= false;
        }else {
            txterrmobile.setVisibility(View.INVISIBLE);
        }
        if (!val_isemailreg.matcher(strusername).matches()){
            txterrusername.setVisibility(View.VISIBLE);
            isvalid= false;
        }else {
            txterrusername.setVisibility(View.INVISIBLE);
        }
        if (strpassword.length()<6){
            txterrpassword.setVisibility(View.VISIBLE);
            isvalid= false;
        }else {
            txterrpassword.setVisibility(View.INVISIBLE);
        }

        return isvalid;
    }
}


/*

*/