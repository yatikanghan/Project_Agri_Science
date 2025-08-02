package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Pendingproductdetail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pendingproductdetail);
        Intent intent=getIntent();
        String strproductid=intent.getStringExtra("productclickid");

        TextView txtpname=findViewById(R.id.producttitletxt);
        TextView txtpbrand=findViewById(R.id.txtproductbrand);
        TextView txtproductmrptxt=findViewById(R.id.productmrptxt);
        TextView txtproductsellingprice=findViewById(R.id.productsellingpricetxt);
        TextView txtproductdiscount=findViewById(R.id.productdiscounttxt);
        TextView txtmybranddetail=findViewById(R.id.txtmybranddetail);
        TextView txtmycategorydetail=findViewById(R.id.txtmycategorydetail);
        RatingBar avgratingbar=findViewById(R.id.productavgrating);
        ImageView productimageview=findViewById(R.id.product_image);
        TextView txtproductstorename=findViewById(R.id.txtproductstorename);
        TextView txtproductsellername=findViewById(R.id.txtproductsellername);
        TextView txtproductdesc=findViewById(R.id.txtproductdesc);
        TextView txtprodstatus=findViewById(R.id.txtproductstaus);
        TextView txtproductstock=findViewById(R.id.txtproductstock);
        Button btndeletependingproduct=findViewById(R.id.btndeletependingproduct);

        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please Wait...");
        progressDialog.setCancelable(false);
        progressDialog.setMessage("Loading...");
        progressDialog.show();

        CardView btnproductdeactive=findViewById(R.id.btnproductdeactive);
        CardView btnproductactive=findViewById(R.id.btnproductactive);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Products").child(strproductid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_Product myproduct=snapshot.getValue(Model_Product.class);
                try {
                    txtpname.setText(myproduct.getProductname());
                }
                catch (Exception e){

                }
                try {
                    txtpbrand.setText(myproduct.getBrandname());
                }
                catch (Exception e){

                }
                try {
                    txtproductmrptxt.setText(myproduct.getProductmrp());
                }
                catch (Exception e){

                }
                try {
                    txtproductsellingprice.setText("₹ "+myproduct.getSellingprice());
                }
                catch (Exception e){

                }
                try {
                    int discount=100-((Integer.parseInt(myproduct.getSellingprice()) * 100)/ Integer.parseInt(myproduct.getProductmrp()));
                    txtproductdiscount.setText(String.valueOf(discount)+"% off");
                }
                catch (Exception e){

                }
                try {
                    txtmybranddetail.setText(myproduct.getBrandname());
                }
                catch (Exception e){

                }
                try {
                    txtmycategorydetail.setText(myproduct.getProductcategory());
                }
                catch (Exception e){

                }
                try {
                    txtprodstatus.setText(myproduct.getProduct_status());
                }
                catch (Exception e){

                }
                try {
                    txtproductstock.setText(myproduct.getProductstock());
                }
                catch (Exception e){

                }
                try {
                    avgratingbar.setRating(1.0f);
                }
                catch (Exception e){

                }
                try {
                    Picasso.get().load(myproduct.getProductimage()).into(productimageview);
                }
                catch (Exception e){

                }
                try {
                    txtproductdesc.setText(myproduct.getProductdesc());
                }
                catch (Exception e){

                }

                try { database.getReference().child("Sellers").child(myproduct.getSellerid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Model_registerseller mysellermodel=snapshot.getValue(Model_registerseller.class);
                        progressDialog.dismiss();
                        txtproductstorename.setText(mysellermodel.getSellerstorename());
                        txtproductsellername.setText(mysellermodel.getSellername());


                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
                }catch (Exception e){

                }
                database.getReference().child("Sellers").child(myproduct.getSellerid()).child("seller_status").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        String a=snapshot.getValue(String.class);
                        if (a.equalsIgnoreCase("Suspended")){
                            btnproductactive.setVisibility(View.INVISIBLE);
                            btnproductdeactive.setVisibility(View.INVISIBLE);
                        }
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


//        ================== btn deactive =========================

        btnproductdeactive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(Pendingproductdetail.this);
                builder.setTitle("Deactive Product !");
                builder.setMessage("Are you sure?");
                builder.setCancelable(false);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                        database.getReference().child("Products").child(strproductid).child("product_status").setValue("Deactive").addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                Toast.makeText(Pendingproductdetail.this, "Product Deactivated", Toast.LENGTH_SHORT).show();
//                                Intent intent1=new Intent(Pendingproductdetail.this,approveproduct.class);
//                                startActivity(intent1);
                                finish();
                            }
                        });

                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                       dialogInterface.dismiss();
                    }
                });
                AlertDialog alertDialog= builder.create();
                alertDialog.show();
            }
        });
//        ================== btn active =========================

        btnproductactive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(Pendingproductdetail.this);
                builder.setTitle("Active Product !");
                builder.setMessage("Are you sure?");
                builder.setCancelable(false);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                        database.getReference().child("Products").child(strproductid).child("product_status").setValue("Active").addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if (task.isSuccessful()){
                                    Toast.makeText(Pendingproductdetail.this, "Product Activated", Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            }
                        });

                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog alertDialog= builder.create();
                alertDialog.show();
            }
        });
//        ================== btn delete =========================




//        ------------------------------------------------ feed ------------------------------------------
        RecyclerView orderfeedrecyclerview=findViewById(R.id.productreviewrecycler);
        ArrayList<feedback_model> arrfeedback=new ArrayList<>();
        orderfeedrecyclerview.setLayoutManager(new LinearLayoutManager(this));
        OrderFeedback_Adapter myadapter=new OrderFeedback_Adapter(arrfeedback,getApplicationContext());
        TextView nodataforreview=findViewById(R.id.nodataforreview);
        orderfeedrecyclerview.setAdapter(myadapter);


        OrderFeedback_Adapter myfeedadapter=new OrderFeedback_Adapter(arrfeedback,getApplicationContext());
        database.getReference().child("Products").child(strproductid).child("feedback").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){

                    nodataforreview.setVisibility(View.GONE);
                    arrfeedback.clear();
                    for (DataSnapshot dataSnapshot: snapshot.getChildren()){
                        feedback_model myfeed=dataSnapshot.getValue(feedback_model.class);
                        arrfeedback.add(myfeed);
                    }
                    myadapter.notifyDataSetChanged();

                }
                else {
                    nodataforreview.setVisibility(View.VISIBLE);

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}