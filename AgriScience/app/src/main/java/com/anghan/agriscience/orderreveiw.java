package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.Date;

public class orderreveiw extends AppCompatActivity {
    boolean isfeedbackdatavalid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orderreveiw);
        RatingBar ratingBar=findViewById(R.id.seller_ratingbar);
        EditText txtclientreview=findViewById(R.id.seller_review);
        TextView err_rating=findViewById(R.id.err_rating);
        TextView err_review=findViewById(R.id.err_review);


        ImageView txtprodimg=findViewById(R.id.txtprodimage);
        TextView txtprodtitle=findViewById(R.id.txtprodtitle);
        TextView txtprodbrand=findViewById(R.id.txtbrandname);
        TextView txtorderprice=findViewById(R.id.txttotalprice);
        TextView txtorderqty=findViewById(R.id.txtorderqty);

        isfeedbackdatavalid=true;

        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        Intent intent=getIntent();
        String strorderid=intent.getStringExtra("orderid");

        database.getReference().child("Orders").child(strorderid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_Order myorder=snapshot.getValue(Model_Order.class);
                database.getReference().child("Products").child(myorder.getProductid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Model_product myprod=snapshot.getValue(Model_product.class);
                        txtprodtitle.setText(myprod.getProductname());
                        txtprodbrand.setText(myprod.getBrandname());
                        txtorderqty.setText(myorder.getOrderqty());
                        txtorderprice.setText(myorder.getOrderamount());
                        Picasso.get().load(myprod.getProductimage()).into(txtprodimg);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        Button btnclientgivefeedback=findViewById(R.id.btnclientgivefeedback);
        Date date=new Date();
        btnclientgivefeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strdate=String.valueOf(date.getTime());
                String strratingstar=String.valueOf(ratingBar.getRating());
                String strreview=txtclientreview.getText().toString();
                isfeedbackdatavalid=validatefeed(strratingstar,strreview);
                if (isfeedbackdatavalid){
                    database.getReference().child("Orders").child(strorderid).addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            Model_Order myorder=snapshot.getValue(Model_Order.class);
                            String feedid="f"+String.valueOf(date.getTime());
                            String dateee=getcurrentdate();
                            feedback_model myfeed=new feedback_model(feedid,mAuth.getUid(),myorder.getProductid(),strorderid,strratingstar,strreview,dateee);
                            database.getReference().child("Products").child(myfeed.getProductid()).child("feedback").child(feedid).setValue(myfeed).addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    finish();
                                }
                            });
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

                }
                else {
                    Toast.makeText(orderreveiw.this, "something wrong", Toast.LENGTH_SHORT).show();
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

    private String getcurrentdate() {
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        String str = formatter.format(date);
        return str;
    }
}