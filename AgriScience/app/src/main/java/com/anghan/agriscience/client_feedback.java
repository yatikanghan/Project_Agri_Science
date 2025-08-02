package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class client_feedback extends AppCompatActivity {
    boolean isfeedbackdatavalid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_feedback);
        RatingBar ratingBar=findViewById(R.id.seller_ratingbar);
        EditText txtclientreview=findViewById(R.id.seller_review);
        TextView err_rating=findViewById(R.id.err_rating);
        TextView err_review=findViewById(R.id.err_review);
        isfeedbackdatavalid=true;

        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        Button btnclientgivefeedback=findViewById(R.id.btnclientgivefeedback);
        Date date=new Date();
        btnclientgivefeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strdate=new SimpleDateFormat("dd-mm-yyyy").format(Calendar.getInstance().getTime());
                String strratingstar=String.valueOf(ratingBar.getRating());
                String strreview=txtclientreview.getText().toString();
                isfeedbackdatavalid=validatefeed(strratingstar,strreview);
                if (isfeedbackdatavalid){
                    Model_Feedback myfeedback=new Model_Feedback(mAuth.getUid().toString(),strratingstar,strreview,strdate);
                    database.getReference().child("Client_Feedback").child(mAuth.getUid().toString()).setValue(myfeedback).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){
                                Toast.makeText(client_feedback.this, "Thank you for Feedback", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        }
                    });
                }
                else {
                    Toast.makeText(client_feedback.this, "something wrong", Toast.LENGTH_SHORT).show();
                }
            }

            private boolean validatefeed(String strratingstar, String strreview) {
                boolean isvalid=true;
                if (strratingstar.equals("0.0")){
                    err_rating.setVisibility(View.VISIBLE);
                    isvalid=false;
                }
                else {
                    err_rating.setVisibility(View.INVISIBLE);
                }
                if (strreview.length()<1){
                    err_review.setVisibility(View.VISIBLE);
                    isvalid=false;
                }else {
                    err_review.setVisibility(View.INVISIBLE);
                }
                return isvalid;
            }
        });
    }
}