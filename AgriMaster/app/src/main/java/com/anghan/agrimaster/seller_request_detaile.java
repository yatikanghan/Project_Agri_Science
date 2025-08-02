package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Date;

public class seller_request_detaile extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_request_detaile);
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
        CardView seller_request_reject=findViewById(R.id.seller_request_reject);
        CardView seller_request_approved=findViewById(R.id.seller_request_approved);




        Date date=new Date();
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        AlertDialog.Builder builder=new AlertDialog.Builder(seller_request_detaile.this);
        database.getReference().child("Seller_Approval_Request").child(strseller_request_id).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_registerseller mymodelregister=snapshot.getValue(Model_registerseller.class);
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


                 seller_request_approved.setOnClickListener(new View.OnClickListener() {
                     @Override
                     public void onClick(View view) {

                         builder.setCancelable(false);
                         builder.setTitle("!Approve Seller");
                         builder.setMessage("Are you sure ?");
                         builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                             @Override
                             public void onClick(DialogInterface dialogInterface, int i) {
                                 String strnewsellerid="seller_"+date.getTime();
                                 mymodelregister.setSeller_request_id(strnewsellerid);
                                 mymodelregister.setSeller_status("Approved");
                                 database.getReference().child("Sellers").child(strnewsellerid).setValue(mymodelregister).addOnCompleteListener(new OnCompleteListener<Void>() {
                                     @Override
                                     public void onComplete(@NonNull Task<Void> task) {
                                         if (task.isSuccessful()){
                                             database.getReference().child("Seller_Approval_Request").child(strseller_request_id).child("seller_status").setValue("Approved").addOnCompleteListener(new OnCompleteListener<Void>() {
                                                 @Override
                                                 public void onComplete(@NonNull Task<Void> task) {
                                                     if (task.isSuccessful()){
                                                         Toast.makeText(seller_request_detaile.this, "Approved", Toast.LENGTH_SHORT).show();
                                                         finish();
                                                     }
                                                 }
                                             });
                                         }
                                     }
                                 });
                             }
                         });
                         builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                             @Override
                             public void onClick(DialogInterface dialogInterface, int i) {
                                 dialogInterface.dismiss();
                             }
                         });
                         AlertDialog dialog= builder.create();
                         dialog.show();
                     }
                 });
                seller_request_reject.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        database.getReference().child("Seller_Approval_Request").child(strseller_request_id).child("seller_status").setValue("Rejected").addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if (task.isSuccessful()){
                                    Toast.makeText(seller_request_detaile.this, "Rejected", Toast.LENGTH_SHORT).show();
                                    finish();
                                }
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
}