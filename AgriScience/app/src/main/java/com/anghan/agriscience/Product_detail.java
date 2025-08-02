package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

import java.util.ArrayList;
import java.util.Date;

public class Product_detail extends AppCompatActivity {
    int orderqty;
    boolean isincart=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);
        Intent intent=getIntent();
        String strproductid=intent.getStringExtra("productclickid");
        orderqty=1;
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
        FirebaseAuth mAuth=FirebaseAuth.getInstance();




//        ==================================== qty ===================
        ImageView btnaddqty=findViewById(R.id.btnaddqty);
        ImageView btnremoveqty=findViewById(R.id.btnremoveqty);
        TextView txtorderqty=findViewById(R.id.txtqty);
        btnaddqty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if ((orderqty>=1) && (orderqty<10)){
                    orderqty=orderqty+1;
                    txtorderqty.setText(String.valueOf(orderqty));

                }
            }
        });
        btnremoveqty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if ((orderqty>1) && (orderqty<=10)){
                    orderqty=orderqty-1;
                    txtorderqty.setText(String.valueOf(orderqty));

                }
            }
        });

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Products").child(strproductid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_product myproduct=snapshot.getValue(Model_product.class);
                txtpname.setText(myproduct.getProductname());
                txtpbrand.setText(myproduct.getBrandname());
                txtproductmrptxt.setText(myproduct.getProductmrp());
                txtproductsellingprice.setText(myproduct.getSellingprice());
                int discount=100-((Integer.parseInt(myproduct.getSellingprice()) * 100)/ Integer.parseInt(myproduct.getProductmrp()));
                txtproductdiscount.setText(String.valueOf(discount)+"% off");
                txtmybranddetail.setText(myproduct.getBrandname());
                txtmycategorydetail.setText(myproduct.getProductcategory());
                avgratingbar.setRating(1.0f);
                Picasso.get().load(myproduct.getProductimage()).into(productimageview);
                txtproductdesc.setText(myproduct.getProductdesc());

                database.getReference().child("Sellers").child(myproduct.getSellerid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Model_seller mysellermodel=snapshot.getValue(Model_seller.class);
                        txtproductstorename.setText(mysellermodel.getSellerstorename());
                        txtproductsellername.setText(mysellermodel.getSellername());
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
        database.getReference().child("Products").child(strproductid).child("productstock").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String strcurrentstock=snapshot.getValue(String.class);
                if(Integer.parseInt(strcurrentstock)<=0){
                    txtproductdiscount.setText("");
                    txtproductmrptxt.setText("");
                    txtproductsellingprice.setText("Stock Out");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        CardView btnbuynow=findViewById(R.id.btnbuynow);
        CardView btnaddcart=findViewById(R.id.btnaddcart);
        btnbuynow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mAuth.getCurrentUser()!=null){


                    database.getReference().child("Products").child(strproductid).child("productstock").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            String strcurrentstock=snapshot.getValue(String.class);
                            if(Integer.parseInt(strcurrentstock)>=orderqty){
                                Intent intent1=new Intent(Product_detail.this,Order_addressform.class);
                                intent1.putExtra("orderqty",String.valueOf(orderqty));
                                intent1.putExtra("prodid",strproductid);
                                startActivity(intent1);
                            }
                            else {
                                Toast.makeText(Product_detail.this, strcurrentstock+" Insufficient stock", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                    
                    
                    
                    
                }
                else {
                    Toast.makeText(Product_detail.this, "Sign in require", Toast.LENGTH_SHORT).show();
                    Intent intent1=new Intent(Product_detail.this,signin.class);
                    startActivity(intent1);
                }
            }
        });
        Date date=new Date();
        btnaddcart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mAuth.getCurrentUser()!=null){

                    database.getReference().child("Cartorder").child(mAuth.getUid()).addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Cart mycart=dataSnapshot.getValue(Model_Cart.class);
                                if (mycart.getProductid().equals(strproductid)){
                                   isincart=true;
                                    break;
                                }
                            }
                            if(!isincart){
                                String strcartid=String.valueOf(date.getTime());
                                Model_Cart mycart=new Model_Cart(strcartid,mAuth.getUid().toString(),strproductid,String.valueOf(orderqty));
                                database.getReference().child("Cartorder").child(mAuth.getUid()).child(strcartid).setValue(mycart).addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        if (task.isSuccessful()){
                                            Toast.makeText(Product_detail.this, "Added to Cart", Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                    }
                                });
                            }
                            else {
                                Toast.makeText(Product_detail.this, "Already in Cart", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                else {
                    Toast.makeText(Product_detail.this, "Sign in require", Toast.LENGTH_SHORT).show();
                    Intent intent1=new Intent(Product_detail.this,signin.class);
                    startActivity(intent1);
                }
            }
        });



//        -------------------------------------- feedback ---------------------------------------
        RecyclerView orderfeedrecyclerview=findViewById(R.id.productreviewrecycler);
        ArrayList<feedback_model> arrfeedback=new ArrayList<>();
        orderfeedrecyclerview.setLayoutManager(new LinearLayoutManager(this));
        Feedback_Adapter myadapter=new Feedback_Adapter(arrfeedback,getApplicationContext());
        TextView nodataforreview=findViewById(R.id.nodataforreview);
        orderfeedrecyclerview.setAdapter(myadapter);


        Feedback_Adapter myfeedadapter=new Feedback_Adapter(arrfeedback,getApplicationContext());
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