package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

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

public class Pendingproduct_detail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pendingproduct_detail);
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

                            txtproductstorename.setText(mysellermodel.getSellerstorename());
                            txtproductsellername.setText(mysellermodel.getSellername());

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
                }catch (Exception e){

                }


            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

//        ================== btn delete =========================
        btndeletependingproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(Pendingproduct_detail.this);
                builder.setTitle("Delete Product");
                builder.setMessage("Are you sure ?");
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        database.getReference().child("Products").child(strproductid).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                Toast.makeText(Pendingproduct_detail.this, "delete product successful", Toast.LENGTH_SHORT).show();
                                Intent intent1=new Intent(Pendingproduct_detail.this,Product_pendingapproval.class);
                                startActivity(intent1);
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
                AlertDialog alertDialog=builder.create();
                alertDialog.show();
            }
        });
    }
}