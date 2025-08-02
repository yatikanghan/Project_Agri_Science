package com.anghan.agriscience;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.razorpay.Checkout;
import com.razorpay.PaymentData;
import com.razorpay.PaymentResultListener;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class paymentactivity extends AppCompatActivity implements PaymentResultListener {

    final String AdminName="Agri Science";
    int totalorderprice;
    final int UPI_PAYMENT=101;
    String myupiID="7778873540@paytm";
    String TAG ="main";
    boolean cut;
    Model_Order myorder;
    Model_product myproduct;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paymentactivity);
        totalorderprice=0;
        cut=false;
        Intent intent=getIntent();
        String strprodid=intent.getStringExtra("productid");
        String strorderqty=intent.getStringExtra("orderqty");
        String strphoneno=intent.getStringExtra("orderphone");
        String stradd1=intent.getStringExtra("orderadd1");
        String stradd2=intent.getStringExtra("orderadd2");
        String strcity=intent.getStringExtra("ordercity");
        String strpincode=intent.getStringExtra("orderpincode");
        String strstate=intent.getStringExtra("orderstate");

        TextView txttotalorderprice=findViewById(R.id.txttotalorderprice);
        TextView txtprodtitle=findViewById(R.id.txtprodtitle);
        TextView txtprodbrand=findViewById(R.id.txtprodbrand);
        TextView txtorderqty=findViewById(R.id.txtorderqty);
        TextView txtprice=findViewById(R.id.txtprice);
        TextView txtconfirm_address=findViewById(R.id.txtconfirm_address);
        TextView txtconfirm_mobile=findViewById(R.id.txtconfirm_mobile);
        ImageView txtprodimage=findViewById(R.id.txtprodimage);
        final String[] strsellerid = {null};
        final String[] strprodprestock = {null};
        RadioButton optgpay=findViewById(R.id.optgpay);
//        RadioButton optcod=findViewById(R.id.optcod);

        FirebaseDatabase database= FirebaseDatabase.getInstance();
        database.getReference().child("Products").child(strprodid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                myproduct=snapshot.getValue(Model_product.class);
                totalorderprice=(Integer.parseInt(myproduct.getSellingprice()))*(Integer.parseInt(strorderqty));
                txttotalorderprice.setText("₹ "+String.valueOf(totalorderprice));
                txtprodtitle.setText(myproduct.getProductname());
                txtprodbrand.setText(myproduct.getBrandname());
                txtorderqty.setText(strorderqty);
                txtprice.setText("₹ "+String.valueOf(totalorderprice));
                txtconfirm_address.setText(stradd1 +" \n"+stradd2+" \n"+strcity+" "+strpincode+"\n"+ strstate);
                txtconfirm_mobile.setText(strphoneno);
                strsellerid[0] =myproduct.getSellerid();
                strprodprestock[0] =myproduct.getProductstock();
                {
                    Picasso.get().load(myproduct.getProductimage()).into(txtprodimage);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        FirebaseAuth mAuth=FirebaseAuth.getInstance();

        CardView btnpaynowconfirm = findViewById(R.id.btnpaynowconfirm);
        btnpaynowconfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                ---------- orderid -------------------
                Date d=new Date();
                String strorderid= "odr"+String.valueOf(d.getTime());
//                ----------------------- date -------------------
                SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
                Date date = new Date();
                String strdate =formatter.format(date);
//                --------------------- seller id ------------------

                FirebaseDatabase database= FirebaseDatabase.getInstance();
//                database.getReference().child("Products").child(strprodid).addValueEventListener(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        Model_product myproduct=snapshot.getValue(Model_product.class);

                        if (optgpay.isChecked()){
                            myorder=new Model_Order(strorderid,mAuth.getUid().toString(), strsellerid[0].toString(),strprodid,strorderqty,String.valueOf(totalorderprice),stradd1,stradd2,strcity,strstate,strpincode,strdate,"Pending","Online",null,"Pending");
                            gpay(myorder);
                            
                        }
//                        --------------- cod ---------------------------
//                        else if (optcod.isChecked()){
//                            myorder=new Model_Order(strorderid,mAuth.getUid().toString(), strsellerid[0].toString(),strprodid,strorderqty,String.valueOf(totalorderprice),stradd1,stradd2,strcity,strstate,strpincode,strdate,"Pending","COD",null,"Pending");
//                            Ordernow(myorder);
//                            int poststock=Integer.parseInt(strprodprestock[0])-Integer.parseInt(strorderqty);
//                            database.getReference().child("Products").child(strprodid).child("productstock").setValue(String.valueOf(poststock)).addOnCompleteListener(new OnCompleteListener<Void>() {
//                                @Override
//                                public void onComplete(@NonNull Task<Void> task) {
//                                    Intent intent1=new Intent(paymentactivity.this,MainActivity.class);
//                                    startActivity(intent1);
//                                    finish();
//                                }
//                            });
//                        }
//                        ----------------- end cod -----------------------
                        else {
                            Toast.makeText(paymentactivity.this, "Please select payment method", Toast.LENGTH_SHORT).show();
                        }



//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });



            }
        });


    }

    private void gpay(Model_Order myorder) {

        String samount = String.valueOf(myorder.getOrderamount());
        int amount = Math.round(Float.parseFloat(samount) * 100);

        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_xAh8yFyDo6PSAK");
        checkout.setImage(R.drawable.agriscience_black_icon);

        JSONObject object = new JSONObject();
        try {
            object.put("name", "Agri Science");
            object.put("description", "AgriScience Order Payment");
            object.put("theme.color", "");
            object.put("amount", amount);
            object.put("prefill.contact", "7778873540");
            object.put("prefill.email", "yatikanghan883@gmail.com");
            checkout.open(paymentactivity.this, object);
        } catch (JSONException e)
        {
            e.printStackTrace();
        }


    }

    @Override
    public void onPaymentSuccess(String s) {
        myorder.setOrdertransactionid(s);
        Ordernow(myorder);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        int poststock=Integer.parseInt(myproduct.getProductstock())-Integer.parseInt(myorder.getOrderqty());
        database.getReference().child("Products").child(myorder.getProductid()).child("productstock").setValue(String.valueOf(poststock)).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                Intent intent=new Intent(paymentactivity.this,MainActivity.class);
                startActivity(intent);
                finish();

            }
        });
    }

    @Override
    public void onPaymentError(int i, String s) {
        Toast.makeText(this, "Order Payment Failed ", Toast.LENGTH_SHORT).show();
    }



    private void Ordernow(Model_Order myorder) {

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Orders").child(myorder.getOrderid()).setValue(myorder).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {

                if (task.isSuccessful()){

                    Toast.makeText(paymentactivity.this, "your order successfull", Toast.LENGTH_SHORT).show();

                }
            }
        });

    }


}