package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

public class order_detail extends AppCompatActivity {
    boolean alreadyfeed=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_detail);
        getSupportActionBar().hide();
        ImageView backbtn=findViewById(R.id.backbtn);
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please Wait...");
        progressDialog.show();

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
        TextView txtsuppliername=findViewById(R.id.txtsuppliername);
        TextView txtpaymenttype=findViewById(R.id.txtpayment);
        TextView finaldelierystatus=findViewById(R.id.finaldelierystatus);
        TextView txttrackingid=findViewById(R.id.txtordertrackingid);
        TextView txtbrandname=findViewById(R.id.txtbrandname);
        TextView thanksreview=findViewById(R.id.thanksreview);
        TextView lbltrackorder=findViewById(R.id.lbltrackingid);
        Button btntrackorder=findViewById(R.id.btntrackorder);
        TextView txtorderamount=findViewById(R.id.txtorderamount);
        LinearLayout forfeedback=findViewById(R.id.forfeedback);
        CardView writereview=findViewById(R.id.writereview);
        Button btncancelorder=findViewById(R.id.btncancelorder);

        Intent intent=getIntent();
        String strorderid=intent.getStringExtra("clickorderid");
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        btncancelorder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                builder.setTitle("Are you sure!!");
                builder.setMessage("You want to cancelled order.");
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        database.getReference().child("Orders").child(strorderid).child("status").setValue("Cancelled").addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                finish();
                            }
                        });
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        progressDialog.dismiss();
                    }
                });
                AlertDialog alertDialog= builder.create();
                alertDialog.show();

            }
        });
        database.getReference().child("Orders").child(strorderid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_Order myorder=snapshot.getValue(Model_Order.class);
                if ((myorder.getStatus().equalsIgnoreCase("pending")) || (myorder.getStatus().equalsIgnoreCase("Cancelled"))){
                    btntrackorder.setVisibility(View.INVISIBLE);
                   if(myorder.getStatus().equalsIgnoreCase("Cancelled")){

                       lbltrackorder.setText("Refund Status");
                   }
                    if(myorder.getStatus().equalsIgnoreCase("pending")){
                       btncancelorder.setVisibility(View.VISIBLE);
                    }
                }
                btntrackorder.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent browserIntent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.delhivery.com/track/package/"+myorder.getTrackingid()));
                        startActivity(browserIntent);
                    }
                });
                database.getReference().child("Products").child(myorder.getProductid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        Model_product myproduct=snapshot.getValue(Model_product.class);
                        Picasso.get().load(myproduct.getProductimage().toString()).into(txtprodimg);
                        txtprodtitle.setText(myproduct.getProductname());
                        txtorderqty.setText(myorder.getOrderqty());
                        txtorderprice.setText(myorder.getOrderamount());
                        txtorderid.setText(myorder.getOrderid());
                        txtorderdate.setText(myorder.getDate());
                        finaldelierystatus.setText(myorder.getStatus());
                        txtbrandname.setText(myproduct.getBrandname());
                        txtpaymenttype.setText(myorder.getPaymenttype());
                        txtorderamount.setText(myorder.getOrderamount());
                        try{
                            txttransactionid.setText(myorder.getOrdertransactionid());
                        }
                        catch(Exception e){}
                        if(myorder.getStatus().equals("Delivered")){

                        }
                        if (myorder.getStatus().equals("In Transist") || myorder.getStatus().equals("Delivered")){
                            txttrackingid.setText(myorder.getTrackingid());

                        }
                        if (myorder.getStatus().equals("Delivered")){
                            forfeedback.setVisibility(View.VISIBLE);

                            database.getReference().child("Products").child(myproduct.getProductid()).child("feedback").addValueEventListener(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {

                                        for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                            feedback_model myfeed=dataSnapshot.getValue(feedback_model.class);
                                            if(myfeed.getOrderid().toString().equals(strorderid)){
                                                alreadyfeed=true;

                                                break;
                                            }

                                        }
                                        if (alreadyfeed){
                                            thanksreview.setVisibility(View.VISIBLE);
                                            writereview.setVisibility(View.INVISIBLE);
                                        }
                                        else {
                                            thanksreview.setVisibility(View.INVISIBLE);
                                            writereview.setVisibility(View.VISIBLE);
                                        }


                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {

                                }
                            });

                        }
                        database.getReference().child("Sellers").child(myorder.getSellerid()).addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                Model_registerseller seller=snapshot.getValue(Model_registerseller.class);
                                txtsuppliername.setText(seller.getSellerstorename());
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                        writereview.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                Intent intent1=new Intent(order_detail.this,orderreveiw.class);
                                intent1.putExtra("orderid",strorderid);
                                startActivity(intent1);

                            }
                        });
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
                progressDialog.dismiss();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        writereview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1=new Intent(order_detail.this,orderreveiw.class);
                intent1.putExtra("orderid",strorderid);
                startActivity(intent1);

            }
        });




    }
}