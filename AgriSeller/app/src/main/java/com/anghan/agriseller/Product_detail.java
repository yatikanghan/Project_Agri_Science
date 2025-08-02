package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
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

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.regex.Pattern;

public class Product_detail extends AppCompatActivity {
    boolean isproductvalid;
    Pattern val_indigitreg = Pattern.compile("[0-9a-zA-Z- ',]+");
    String strprid;
    Model_Product myproduct;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);
        Intent intent=getIntent();
        String strproductid=intent.getStringExtra("productclickid");
        strprid=intent.getStringExtra("productclickid");

        ProgressDialog progressDialog=new ProgressDialog(Product_detail.this);
        progressDialog.setTitle("Please Wait ...");
        progressDialog.setMessage("progress");
        progressDialog.setCancelable(false);
        progressDialog.show();


        TextView txtpname=findViewById(R.id.producttitletxt);
        TextView txtpbrand=findViewById(R.id.txtproductbrand);
        EditText txtproductmrptxt=findViewById(R.id.productmrptxt);
        EditText txtproductsellingprice=findViewById(R.id.productsellingpricetxt);
        TextView txtproductdiscount=findViewById(R.id.productdiscounttxt);
        TextView txtmybranddetail=findViewById(R.id.txtmybranddetail);
        TextView txtmycategorydetail=findViewById(R.id.txtmycategorydetail);
        RatingBar avgratingbar=findViewById(R.id.productavgrating);
        ImageView productimageview=findViewById(R.id.product_image);
        TextView txtproductstorename=findViewById(R.id.txtproductstorename);
        TextView txtproductsellername=findViewById(R.id.txtproductsellername);
        EditText txtproductdesc=findViewById(R.id.txtproductdesc);
        TextView txtprodstatus=findViewById(R.id.txtproductstaus);
        EditText txtproductstock=findViewById(R.id.txtproductstock);
        Button btndeletependingproduct=findViewById(R.id.btndeletependingproduct);
        Button btnupdateproduct=findViewById(R.id.btnupdateproduct);

        TextView errpname=findViewById(R.id.err_pname);
        TextView errpstock=findViewById(R.id.err_pstock);
        TextView errpmrp=findViewById(R.id.err_pmrp);
        TextView errpsellprice=findViewById(R.id.err_psellprice);
        TextView errpdesc=findViewById(R.id.err_pdesc);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Products").child(strproductid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                myproduct=snapshot.getValue(Model_Product.class);
                progressDialog.dismiss();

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
                    txtproductsellingprice.setText(myproduct.getSellingprice());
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

//        -------------------------------------- feedback ---------------------------------------
        RecyclerView orderfeedrecyclerview=findViewById(R.id.productreviewrecycler);
        ArrayList<feedback_model> arrfeedback=new ArrayList<>();
        orderfeedrecyclerview.setLayoutManager(new LinearLayoutManager(this));
        OdAdapter myadapter=new OdAdapter(arrfeedback,getApplicationContext());
        TextView nodataforreview=findViewById(R.id.nodataforreview);
        orderfeedrecyclerview.setAdapter(myadapter);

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

//        ================== btn Update =========================

        btnupdateproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strprodname=txtpname.getText().toString();
                String strprodmrp=txtproductmrptxt.getText().toString();
                String strprodstock=txtproductstock.getText().toString();
                String strsellingprice=txtproductsellingprice.getText().toString();
                String strproddesc=txtproductdesc.getText().toString();
                isproductvalid=isproductdetailvalidate(strprodname,strprodmrp,strprodstock,strsellingprice,strproddesc);
                if (isproductvalid){
                    progressDialog.show();
                    myproduct.setProductname(strprodname);
                    myproduct.setProductstock(strprodstock);
                    myproduct.setProductmrp(strprodmrp);
                    myproduct.setSellingprice(strsellingprice);
                    myproduct.setProductdesc(strproddesc);
                    updateproduct(myproduct);
                    progressDialog.dismiss();
                }



            }

            private boolean isproductdetailvalidate(String strprodname, String strprodmrp, String strprodstock, String strsellingprice, String strproddesc) {
                boolean isvalid=true;
                if(strprodmrp.equals("")){
                    errpmrp.setVisibility(View.VISIBLE);
                    strprodmrp="0";
                    isvalid=false;
                }
                else {
                    errpmrp.setVisibility(View.INVISIBLE);
                }
                if(strsellingprice.equals("")){
                    errpsellprice.setVisibility(View.VISIBLE);
                    strsellingprice="0";
                    isvalid=false;
                }
                else {
                    errpsellprice.setVisibility(View.INVISIBLE);
                }
                if(strprodstock.equals("")){
                    errpstock.setVisibility(View.VISIBLE);
                    strprodstock="0";
                    isvalid=false;
                }
                else {
                    errpstock.setVisibility(View.INVISIBLE);
                }
                if (!val_indigitreg.matcher(strprodname).matches()) {
                    errpname.setVisibility(View.VISIBLE);
                    errpname.setText("invalid product name");
                    isvalid=false;
                }
                else {
                    errpname.setVisibility(View.INVISIBLE);
                }


                if ((Integer.parseInt(strprodmrp)<Integer.parseInt(strsellingprice)) || (Integer.parseInt(strsellingprice)<100))
                {
                    errpmrp.setVisibility(View.VISIBLE);
                    errpsellprice.setVisibility(View.VISIBLE);
                    errpmrp.setText("invalid product MRP");
                    errpsellprice.setText("product price atleast 100 Rs");
                    isvalid=false;
                }
                else {
                    errpmrp.setVisibility(View.INVISIBLE);
                    errpsellprice.setVisibility(View.INVISIBLE);
                }

                if (Integer.parseInt(strprodstock)<0){
                    errpstock.setVisibility(View.VISIBLE);
                    errpstock.setText("invalid stock");
                    isvalid=false;
                }
                else {
                    errpstock.setVisibility(View.INVISIBLE);
                }
                if (strproddesc.length()<10){
                    errpdesc.setVisibility(View.VISIBLE);
                    errpstock.setText("invalid description");
                    isvalid=false;
                }
                else {
                    errpdesc.setVisibility(View.INVISIBLE);
                }


                return isvalid;

            }
        });

//        ================== btn delete =========================
        btndeletependingproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(Product_detail.this);
                builder.setTitle("Deactive Product");
                builder.setMessage("Are you sure ?");
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        database.getReference().child("Products").child(strproductid).child("product_status").setValue("Deactive").addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                Toast.makeText(Product_detail.this, "Deactive product successful", Toast.LENGTH_SHORT).show();
                                Intent intent1=new Intent(Product_detail.this,Product_manageproduct.class);
                                startActivity(intent1);
                                finish();
                            }
                        });
//                        database.getReference().child("Products").child(strproductid).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
//                            @Override
//                            public void onComplete(@NonNull Task<Void> task) {
//                                Toast.makeText(Product_detail.this, "delete product successful", Toast.LENGTH_SHORT).show();
//                                Intent intent1=new Intent(Product_detail.this,Product_manageproduct.class);
//                                startActivity(intent1);
//                                finish();
//                            }
//                        });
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

    private void updateproduct(Model_Product myupdateproduct) {
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Products").child(strprid).setValue(myupdateproduct).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {

                Toast.makeText(Product_detail.this, "product updated", Toast.LENGTH_SHORT).show();
                Log.d("dddddd","000");
                finish();
            }
        });
    }
}