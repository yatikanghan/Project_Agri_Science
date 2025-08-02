package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

public class Order_addressform extends AppCompatActivity {
    boolean isaddvalid;
    boolean doubleBackToExitPressedOnce = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_addressform);
        Intent intent=getIntent();
        String strorderqty=intent.getStringExtra("orderqty");
        String strprodid=intent.getStringExtra("prodid");


//        --------------------- data -------------------------------
        ImageView prodimg=findViewById(R.id.txtprodimage);
        TextView txtprodtitle=findViewById(R.id.txtprodtitle);
        TextView txtbrandname=findViewById(R.id.txtprodbrand);
        TextView txtorderqty=findViewById(R.id.txtorderqty);
        TextView txttotalprice=findViewById(R.id.txtprice);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Products").child(strprodid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_product myproduct=snapshot.getValue(Model_product.class);
                try {
                    Picasso.get().load(Uri.parse(myproduct.getProductimage())).into(prodimg);
                }
                catch (Exception e){

                }
                txtprodtitle.setText(myproduct.getProductname());
                txtbrandname.setText(myproduct.getBrandname());
                txtorderqty.setText(strorderqty);
                int totalprice=Integer.parseInt(myproduct.getSellingprice())*Integer.parseInt(strorderqty);
                txttotalprice.setText("₹ "+String.valueOf(totalprice));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });





//        -------------------------------------------------------------


        EditText txtaddressline1=findViewById(R.id.txtaddressline1);
        EditText txtaddressline2=findViewById(R.id.txtaddressline2);
        EditText txtcity=findViewById(R.id.txtcity);
        EditText txtpincode=findViewById(R.id.txtpincode);
        EditText txtstate=findViewById(R.id.txtstate);
        EditText txtphone=findViewById(R.id.txtphone);

        TextView erradd1=findViewById(R.id.erradd1);
        TextView erradd2=findViewById(R.id.erradd2);
        TextView errcity=findViewById(R.id.erraddcity);
        TextView errpincode=findViewById(R.id.erraddpincode);
        TextView errstate=findViewById(R.id.errstate);
        TextView errphone=findViewById(R.id.errphone);



        Button btnnexttopayment=findViewById(R.id.btnnexttopayment);
        btnnexttopayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String stradd1=txtaddressline1.getText().toString();
                String stradd2=txtaddressline2.getText().toString();
                String strcity=txtcity.getText().toString();
                String strpincode=txtpincode.getText().toString();
                String strstate=txtstate.getText().toString();
                String strphone=txtphone.getText().toString();

                isaddvalid=validatedata(stradd1,stradd2,strcity,strpincode,strstate,strphone);

                if (isaddvalid){
                    Intent intent1=new Intent(Order_addressform.this,paymentactivity.class);
                    intent1.putExtra("productid",strprodid);
                    intent1.putExtra("orderqty",strorderqty);
                    intent1.putExtra("orderphone",strphone);
                    intent1.putExtra("orderadd1",stradd1);
                    intent1.putExtra("orderadd2",stradd2);
                    intent1.putExtra("ordercity",strcity);
                    intent1.putExtra("orderpincode",strpincode);
                    intent1.putExtra("orderstate",strstate);
                    startActivity(intent1);
                    finish();
                }
                else {
                    Toast.makeText(Order_addressform.this, "fail", Toast.LENGTH_SHORT).show();
                }


            }

            private boolean validatedata(String stradd1, String stradd2, String strcity, String strpincode, String strstate,String strphone) {
                boolean isvalid=true;
                if (stradd1.length()<8){
                    erradd1.setVisibility(View.VISIBLE);
                    erradd1.setText("* It must hold at least 6 char");
                    isvalid=false;
                }
                else {
                    erradd1.setVisibility(View.INVISIBLE);
                }
                if (strphone.length()!=10){
                    errphone.setVisibility(View.VISIBLE);
                    errphone.setText("* mobile number must have 10 digit");
                    isvalid=false;
                }
                else {
                    errphone.setVisibility(View.INVISIBLE);
                }
                if (stradd2.length()<8){
                    erradd2.setVisibility(View.VISIBLE);
                    erradd2.setText("* It must hold at least 8 char");
                    isvalid=false;
                }
                else {
                    erradd2.setVisibility(View.INVISIBLE);
                }
                if (strcity.length()<=1){
                    errcity.setVisibility(View.VISIBLE);
                    errcity.setText("* Invalid city name");
                    isvalid=false;
                }
                else {
                    errcity.setVisibility(View.INVISIBLE);
                }
                if (strpincode.length()!=6){
                    errpincode.setVisibility(View.VISIBLE);
                    errpincode.setText("* Pincode must have 6 char");
                    isvalid=false;
                }
                else {
                    errpincode.setVisibility(View.INVISIBLE);
                }
                if (strstate.length()<1){
                    errstate.setVisibility(View.VISIBLE);
                    errstate.setText("* invalid State name");
                    isvalid=false;
                }
                else {
                    errstate.setVisibility(View.INVISIBLE);
                }
                return isvalid;
            }
        });




    }


}