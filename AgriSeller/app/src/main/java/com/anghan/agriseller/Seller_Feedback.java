package com.anghan.agriseller;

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
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Seller_Feedback extends AppCompatActivity {
    boolean isfeedbackdatavalid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_feedback);
        RatingBar ratingBar=findViewById(R.id.seller_ratingbar);
        EditText txtsellerreview=findViewById(R.id.seller_review);
        TextView err_rating=findViewById(R.id.err_rating);
        TextView err_review=findViewById(R.id.err_review);
        isfeedbackdatavalid=true;
        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String autosellerusername = adminlogin.getString("sellerusername", "");
        String autosellerpassword = adminlogin.getString("sellerpassword", "");
        String autosellerid = adminlogin.getString("sellerid", "");

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        Button btnsellergivefeedback=findViewById(R.id.btnsellergivefeedback);
        Date date=new Date();
        btnsellergivefeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strdate=new SimpleDateFormat("dd-mm-yyyy").format(Calendar.getInstance().getTime());
                String strratingstar=String.valueOf(ratingBar.getRating());
                String strreview=txtsellerreview.getText().toString();
                isfeedbackdatavalid=validatefeed(strratingstar,strreview);
                if (isfeedbackdatavalid){
                    Model_Feedback myfeedback=new Model_Feedback(autosellerid,strratingstar,strreview,strdate);
                    database.getReference().child("Seller_Feedback").child(autosellerid).setValue(myfeedback).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){
                                Toast.makeText(Seller_Feedback.this, "Thank you for Feedback", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        }
                    });
                }
                else {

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