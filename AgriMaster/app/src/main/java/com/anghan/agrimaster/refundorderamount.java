package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class refundorderamount extends AppCompatActivity {
    Model_Order myorder;
    int pageHeight = 1120;
    int pagewidth = 792;
    Bitmap bmp, scaledbmp;
    Model_User myuser;
    Model_Product myproduct;

    private GoogleApiClient mGoogleApiClient;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_refundorderamount);

        ImageView txtprodimg=findViewById(R.id.txtprodimage);
        TextView txtprodtitle=findViewById(R.id.txtprodtitle);
        TextView txtorderqty=findViewById(R.id.txtorderqty);
        TextView txtorderprice=findViewById(R.id.txttotalprice);
        TextView txtorderid=findViewById(R.id.txtorderid);
        TextView txtorderdate=findViewById(R.id.txtorderdate);
        TextView txtcname=findViewById(R.id.txtcname);
        TextView txtcemail=findViewById(R.id.txtcemail);
        TextView txtcmobile=findViewById(R.id.txtcmobile);
        TextView txtorderaddress=findViewById(R.id.txtorderaddress);
        TextView txtcity=findViewById(R.id.txtordercity);
        TextView txtstate=findViewById(R.id.txtorderstate);
        TextView txtpincode=findViewById(R.id.txtorderpin);
        TextView txtstatus=findViewById(R.id.txtorderstatus);
        TextView txtsellerpayment=findViewById(R.id.txtsellerpayment);
        TextView txttransactionid=findViewById(R.id.txttransactionid);
        TextView txtpaymenttype=findViewById(R.id.txtpaymenttype);
        Button btnrefund=findViewById(R.id.btnrefund);


        TextView txtsellerpaymentamount=findViewById(R.id.txtsellerpaymentamount);

        Intent intent=getIntent();
        String strorderid=intent.getStringExtra("clickorderid");

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Orders").child(strorderid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                myorder=snapshot.getValue(Model_Order.class);

                database.getReference().child("Users").child(myorder.getUserid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        myuser=snapshot.getValue(Model_User.class);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
                database.getReference().child("Products").child(myorder.getProductid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        myproduct=snapshot.getValue(Model_Product.class);
                        Picasso.get().load(myproduct.getProductimage().toString()).into(txtprodimg);
                        txtprodtitle.setText(myproduct.getProductname());
                        txtorderqty.setText(myorder.getOrderqty());
                        txtorderprice.setText(myorder.getOrderamount());
                        txtorderid.setText(myorder.getOrderid());
                        txtorderdate.setText(myorder.getDate());
                        String orderamount= myorder.orderamount;
                        String banksettlement=myorder.getOrderamount();
                        txtsellerpaymentamount.setText(banksettlement);
                        database.getReference().child("Users").child(myorder.getUserid()).addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                Model_User myuser=snapshot.getValue(Model_User.class);
                                txtcname.setText(myuser.getStruname());
                                txtcemail.setText(myuser.getStrusername());
                                txtcmobile.setText(myuser.getStrumobile());
                                txtorderaddress.setText(myorder.getAddressline1() + "\n"+myorder.getAddressline2()+"\n"+myorder.getCity()+", "+myorder.getState()+"-"+myorder.getPincode());
                                txtcity.setText(myorder.getCity());
                                txtstate.setText(myorder.getState());
                                txtpincode.setText(myorder.getPincode());
                                txtstatus.setText(myorder.getStatus());
                                txtsellerpayment.setText(myorder.getSellerpaymentstaus());
                                txttransactionid.setText(myorder.getOrdertransactionid());
                                txtpaymenttype.setText(myorder.getPaymenttype());


                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                        if ((myorder.getStatus().equals("Cancelled")) && myorder.getPaymenttype().equals("Online")){
                            btnrefund.setVisibility(View.VISIBLE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
//

                btnrefund.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {


                                                database.getReference().child("Sellers").child(myorder.getSellerid()).addValueEventListener(new ValueEventListener() {
                                                    @Override
                                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                        Model_registerseller myseller=snapshot.getValue(Model_registerseller.class);
                                                        String orderamount= myorder.orderamount;
                                                        String finalbanksettlement=orderamount;
                                                        startActivityForResult(createUPIPaymentIntent(myseller.getSellerupiid(), myseller.getSellerstorename(), finalbanksettlement, "order id : "+myorder.getOrderid()), 1);


                                                    }

                                                    @Override
                                                    public void onCancelled(@NonNull DatabaseError error) {

                                                    }
                                                });
                                                


                    }
                });


            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });



    }


    private Intent createUPIPaymentIntent(String upiId, String name, String amount, String note) {
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("upi://pay?pa=" + "7778873540@paytm" + "&pn=" + name + "&am=" + amount + "&cu=INR&tn=" + note));
        Intent chooser = Intent.createChooser(intent, "Pay with...");
        return chooser;
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        if (requestCode == 1) {
            if (resultCode == RESULT_OK || resultCode == 11) {
                Toast.makeText(this, "Payment successful", Toast.LENGTH_SHORT).show();
                database.getReference().child("Orders").child(myorder.getOrderid()).child("sellerpaymentstaus").setValue("Paid").addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {

                    }
                });
            } else if (resultCode == RESULT_CANCELED) {
                Toast.makeText(this, "Payment cancelled by user", Toast.LENGTH_SHORT).show();
            } else if (resultCode == RESULT_FIRST_USER) {
                Toast.makeText(this, "Payment failed", Toast.LENGTH_SHORT).show();
            }
        }
    }



}