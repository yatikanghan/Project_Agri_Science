package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

public class forgot_password extends AppCompatActivity {
    TextView successms;
    EditText txtemail;
    Button btnforgotpass;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        successms=findViewById(R.id.successmsg);
        txtemail=findViewById(R.id.txtemail_forgot);
        btnforgotpass=findViewById(R.id.btnforgot);

        FirebaseAuth auth = FirebaseAuth.getInstance();

        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setMessage("Please Wait...");
        progressDialog.setTitle("Sending...");

        btnforgotpass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String eemail=txtemail.getText().toString();
                if(!eemail.equals("")){
                    progressDialog.show();
                    auth.sendPasswordResetEmail(eemail)
                            .addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()) {
                                        progressDialog.dismiss();
                                        txtemail.setText("");
                                        btnforgotpass.setVisibility(View.INVISIBLE);
                                        Toast.makeText(forgot_password.this, "Check Your Email", Toast.LENGTH_SHORT).show();
                                        successms.setVisibility(View.VISIBLE);
                                        successms.setText("Check your Email forgot password link has been sended\n also check spam folder");
                                    }
                                }
                            });
                }
                else {
                    Toast.makeText(forgot_password.this, "Please Enter Email", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}