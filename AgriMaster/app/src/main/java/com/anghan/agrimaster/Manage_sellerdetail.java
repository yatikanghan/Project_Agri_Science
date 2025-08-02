package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class Manage_sellerdetail extends AppCompatActivity {
    Model_Product myupdate;
    Model_registerseller mymodelregister;
    Model_registerseller modelRegisterseller;
    boolean isset=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_sellerdetail);
        Intent intent=getIntent();
        String strseller_request_id=intent.getStringExtra("parseseller_request_id");

        TextView txtstorename=findViewById(R.id.txtusername);
        TextView txtsellername=findViewById(R.id.txtsellername);
        TextView txtmobilenumber=findViewById(R.id.txtmobilenumber);
        TextView txtemailaddress=findViewById(R.id.txtemailaddress);
        TextView txtaddress=findViewById(R.id.txtaddress);
        TextView txtdateofbirth=findViewById(R.id.txtdateofbirth);
        TextView txtgender=findViewById(R.id.txtgender);
        TextView txtgstnumver=findViewById(R.id.txtgstnumber);
        TextView txtbankname=findViewById(R.id.txtbankname);
        TextView txtbankaccountnumber=findViewById(R.id.txtaccountnumber);
        TextView txtifsccode=findViewById(R.id.txtifsccode);
        TextView txtupiid=findViewById(R.id.txtupiid);
        TextView txtsellerstatus=findViewById(R.id.txtsellerstatus);


        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please Wait...");
        progressDialog.setMessage("Loading...");
        progressDialog.setCancelable(false);

        Date date=new Date();
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        AlertDialog.Builder builder=new AlertDialog.Builder(Manage_sellerdetail.this);
        database.getReference().child("Sellers").child(strseller_request_id).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                mymodelregister=snapshot.getValue(Model_registerseller.class);
                try{
                    txtstorename.setText(mymodelregister.getSellerstorename());
                }
                catch (Exception e){}
                try{
                    txtsellername.setText(mymodelregister.getSellername());
                }
                catch (Exception e){}
                try{
                    txtmobilenumber.setText(mymodelregister.getSellermobilenumber());
                }
                catch (Exception e){}
                try{
                    txtemailaddress.setText(mymodelregister.getSelleremailaddress());
                }
                catch (Exception e){}
                try{
                    txtaddress.setText(mymodelregister.getSelleraddress());
                }
                catch (Exception e){}
                try{
                    txtdateofbirth.setText(mymodelregister.getSellerdob());
                }
                catch (Exception e){}
                try{
                    txtgender.setText(mymodelregister.getSellergender());
                }
                catch (Exception e){}
                try{
                    txtgstnumver.setText(mymodelregister.getSellergstno());
                }
                catch (Exception e){}
                try{
                    txtbankname.setText(mymodelregister.getSellerbankname());
                }
                catch (Exception e){}
                try{
                    txtbankaccountnumber.setText(mymodelregister.getSelleraccountnumber());
                }
                catch (Exception e){}
                try{
                    txtifsccode.setText(mymodelregister.getSellerifsccode());
                }
                catch (Exception e){}
                try{
                    txtupiid.setText(mymodelregister.getSellerupiid());
                }
                catch (Exception e){}
                try{
                    txtsellerstatus.setText(mymodelregister.getSeller_status());
                }
                catch (Exception e){}



            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        AlertDialog.Builder builder1=new AlertDialog.Builder(Manage_sellerdetail.this);
        CardView btnsuspendseller=findViewById(R.id.btnsuspendseller);
        CardView btnreopenseller=findViewById(R.id.btnreopenseller);
        btnsuspendseller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                progressDialog.show();
                builder1.setTitle("Suspend Seller!!");
                builder1.setTitle("Are you sure?");
                builder1.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {


                        database.getReference().child("Sellers").child(strseller_request_id).child("seller_status").setValue("Suspended").addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {

                            }
                        });

                      /*  database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {

                                for (DataSnapshot dataSnapshot:snapshot.getChildren()) {

                                    myupdate = dataSnapshot.getValue(Model_Product.class);

                                    if (myupdate.getSellerid().equalsIgnoreCase(strseller_request_id)) {

                                                    myupdate.setProduct_status("Deactive");
                                                    database.getReference().child("Products").child(myupdate.getProductid()).setValue(myupdate).addOnSuccessListener(new OnSuccessListener<Void>() {
                                                        @Override
                                                        public void onSuccess(Void unused) {

                                                        }
                                                    });
                                    }

                                }
                                progressDialog.dismiss();
                                finish();
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });*/
                        ArrayList<String> listprod=new ArrayList<>();

                        database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                isset=true;
                                for (DataSnapshot dataSnapshot:snapshot.getChildren()) {
                                    myupdate = dataSnapshot.getValue(Model_Product.class);
                                    if (myupdate.getSellerid().equals(strseller_request_id)){
                                        listprod.add(myupdate.getProductid());
                                    }

                                }
                                for(String strprid:listprod){

                                    database.getReference().child("Sellers").child(strseller_request_id).child("seller_status").addValueEventListener(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            String sellerstatus=snapshot.getValue(String.class);
                                            if (sellerstatus.equalsIgnoreCase("Suspended")){
                                                database.getReference().child("Products").child(strprid).child("product_status").setValue("Deactive").addOnSuccessListener(new OnSuccessListener<Void>() {
                                                    @Override
                                                    public void onSuccess(Void unused) {

                                                    }
                                                });
                                            }

                                        }

                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {

                                        }
                                    });


                                }

                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });




                        progressDialog.dismiss();
                        finish();




                    }


                });
                builder1.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog dialog= builder1.create();
                dialog.show();
                Toast.makeText(Manage_sellerdetail.this, "btn", Toast.LENGTH_SHORT).show();
            }
        });
        AlertDialog.Builder builder2=new AlertDialog.Builder(Manage_sellerdetail.this);
        btnreopenseller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                builder2.setTitle("ReActive Seller");
                builder2.setMessage("Are you sure?");
                builder2.setCancelable(false);
                builder2.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        database.getReference().child("Sellers").child(strseller_request_id).child("seller_status").setValue("Approved").addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                progressDialog.dismiss();
                                Toast.makeText(Manage_sellerdetail.this, "Seller is ReActivated", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        });
                    }
                });
                builder2.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog dialog= builder2.create();
                dialog.show();
            }
        });


    }

}

class YourService extends Service {

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // do your jobs here
        return super.onStartCommand(intent, flags, startId);
    }
}