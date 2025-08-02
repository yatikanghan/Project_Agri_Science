package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Pattern;

public class Add_Product extends AppCompatActivity {
    Uri imguri;
    int intsellprice;
    ImageView product_imgview;
    boolean isproductvalid;
    Pattern val_indigitreg = Pattern.compile("[0-9a-zA-Z- ',]+");
    boolean isexistprod=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        product_imgview=findViewById(R.id.product_image_picker);
        product_imgview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(intent,100);
            }
        });

        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String strsellerid = adminlogin.getString("sellerid", "");

        database.getReference().child("Sellers").child(strsellerid).child("seller_status").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String strsstatus=snapshot.getValue(String.class);

                if (strsstatus.equals("Suspended")){

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        Spinner productcategory=findViewById(R.id.spinnerproductcategory);
        ArrayList<String> arrcategory=new ArrayList<>();
        ArrayAdapter categoryspinneradapter=new ArrayAdapter(Add_Product.this, android.R.layout.simple_spinner_dropdown_item, arrcategory);
        productcategory.setAdapter(categoryspinneradapter);
        database.getReference().child("Product_Category").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    arrcategory.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                        Model_category mycategorymodel=dataSnapshot.getValue(Model_category.class);
                        if (mycategorymodel.getStatus().equalsIgnoreCase("Active")){
                            arrcategory.add(mycategorymodel.getCategoryname());
                        }
                    }
                    categoryspinneradapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        Spinner spinnerproductbrand=findViewById(R.id.spinnerproductbrand);
        ArrayList<String> arrbrand=new ArrayList<>();
        ArrayAdapter brandspinneradapter=new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, arrbrand);
        spinnerproductbrand.setAdapter(brandspinneradapter);
        database.getReference().child("Product_Brand").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrbrand.clear();
                for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                    Model_brand mybrandmodel=dataSnapshot.getValue(Model_brand.class);
                    if (mybrandmodel.getStatus().equalsIgnoreCase("Active")){
                        arrbrand.add(mybrandmodel.getBrandname());

                    }
                }
                brandspinneradapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

//        ============================================ btn add product =======================================================


        EditText txtproducttitle=findViewById(R.id.txtproducttitle);
        EditText txtproductmrp=findViewById(R.id.txtproductmrp);
        EditText txtproductsellprice=findViewById(R.id.txtproductsellprice);
        EditText txtproductstock=findViewById(R.id.txtproductstock);
        EditText txtproductdesc=findViewById(R.id.txtproductdesc);

        TextView errpname=findViewById(R.id.err_pname);
        TextView errpimage=findViewById(R.id.err_pimage);
        TextView errpstock=findViewById(R.id.err_pstock);
        TextView errpmrp=findViewById(R.id.err_pmrp);
        TextView errpsellprice=findViewById(R.id.err_psellprice);
        TextView errpdesc=findViewById(R.id.err_pdesc);
        TextView txttotalprodprice=findViewById(R.id.totalprodprice);

        txtproductsellprice.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (!txtproductsellprice.getText().toString().equals("")){
                    intsellprice= Integer.parseInt(String.valueOf(Integer.parseInt(txtproductsellprice.getText().toString())/100*10));
                    txttotalprodprice.setText("₹ "+ (Integer.parseInt(txtproductsellprice.getText().toString())-intsellprice));
                }
            }
        });


        Date date=new Date();
        String strproductid="product"+String.valueOf(date.getTime());
        StorageReference storage= FirebaseStorage.getInstance().getReference().child("Product_Images").child(strproductid);


        ProgressDialog progressDialog=new ProgressDialog(Add_Product.this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("product upload work in process");
        progressDialog.setCancelable(false);

//        ----------
        Button btnaddproduct=findViewById(R.id.btnaddproduct);
        btnaddproduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isexistprod=false;

                String strproductname=txtproducttitle.getText().toString();
                String strcategoryid=productcategory.getSelectedItem().toString();
                String strbrandid=spinnerproductbrand.getSelectedItem().toString();
                String strproductmrp=txtproductmrp.getText().toString();
                String strsellingprice=txtproductsellprice.getText().toString();
                String strproductstock=txtproductstock.getText().toString();
                String strproductdesc=txtproductdesc.getText().toString();

                isproductvalid=isproductdetailvalidate(strproductid,strproductname,strcategoryid,strbrandid,strproductmrp,strsellingprice,strproductstock,strproductdesc);
                if (isproductvalid){
                    database.getReference().child("Products").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_Product mypr=dataSnapshot.getValue(Model_Product.class);
                                if (mypr.getProductname().equals(strproductname)){
                                    isexistprod=true;
                                    break;
                                }
                            }
                            if (!isexistprod){
                                progressDialog.show();
                                storage.putFile(imguri).addOnCompleteListener(new OnCompleteListener<UploadTask.TaskSnapshot>() {
                                    @Override
                                    public void onComplete(@NonNull Task<UploadTask.TaskSnapshot> task) {
                                        if (task.isSuccessful()){
                                            storage.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                                @Override
                                                public void onSuccess(Uri uri) {
                                                    String strproductimageurl=uri.toString();
                                                    String finalprice=txtproductsellprice.getText().toString();

                                                    Model_Product myaddproductmodel=new Model_Product(strproductid,strsellerid,strproductname,strproductimageurl,strcategoryid,strbrandid,strproductstock,strproductmrp,finalprice,strproductdesc);
                                                    database.getReference().child("Products").child(strproductid).setValue(myaddproductmodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                                                        @Override
                                                        public void onComplete(@NonNull Task<Void> task) {
                                                            if (task.isSuccessful()){
                                                                progressDialog.dismiss();
                                                                Toast.makeText(Add_Product.this, "Product Successfully Uploaded", Toast.LENGTH_SHORT).show();
                                                                Intent intent=new Intent(Add_Product.this,Home_Page.class);
                                                                startActivity(intent);
                                                                finish();
                                                            }
                                                            else {
                                                                progressDialog.dismiss();
                                                                Toast.makeText(Add_Product.this, "Check Your Connection", Toast.LENGTH_SHORT).show();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        else {
                                            task.addOnFailureListener(new OnFailureListener() {
                                                @Override
                                                public void onFailure(@NonNull Exception e) {
                                                    Log.d("sssss",e.toString());

                                                }
                                            });
                                        }
                                    }
                                });
                            }
                            else {
                                errpname.setVisibility(View.VISIBLE);
                                errpname.setText("Product name is already exists");
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });


                }
                else {
                    Toast.makeText(Add_Product.this, "issue", Toast.LENGTH_SHORT).show();
                }
            }

            private boolean isproductdetailvalidate(String strproductid, String strproductname, String strcategoryid, String strbrandid, String strproductmrp, String strsellingprice, String strproductstock, String strproductdesc) {
                boolean isvalid=true;
                if(strproductmrp.equals("")){
                    errpmrp.setVisibility(View.VISIBLE);
                    strproductmrp="0";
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
                if(strproductstock.equals("")){
                    errpstock.setVisibility(View.VISIBLE);
                    strproductstock="0";
                    isvalid=false;
                }
                else {
                    errpstock.setVisibility(View.INVISIBLE);
                }
                if (strproductname.equals("")) {
                    errpname.setVisibility(View.VISIBLE);
                    errpname.setText("invalid product name");
                    isvalid=false;
                }
                else {
                    errpname.setVisibility(View.INVISIBLE);
                }

                try {
                    if (imguri.equals(null)){
                        errpimage.setVisibility(View.VISIBLE);
                        errpimage.setText("invalid image");
                        isvalid=false;
                    }
                    else {
                        errpimage.setVisibility(View.INVISIBLE);
                    }
                }
                catch (Exception e){
                    errpimage.setVisibility(View.VISIBLE);
                    errpimage.setText("Image Not Found");
                    isvalid=false;
                }

                if ((Integer.parseInt(strproductmrp)<Integer.parseInt(strsellingprice)) || (Integer.parseInt(strsellingprice)<100))
                {
                    errpmrp.setVisibility(View.VISIBLE);
                    errpsellprice.setVisibility(View.VISIBLE);
                    errpmrp.setText("invalid product MRP");
                    errpsellprice.setText("invalid product price ");
                    isvalid=false;
                }
                else {
                    errpmrp.setVisibility(View.INVISIBLE);
                    errpsellprice.setVisibility(View.INVISIBLE);
                }

                if (Integer.parseInt(strproductstock)<1){
                    errpstock.setVisibility(View.VISIBLE);
                    errpstock.setText("invalid stock");
                    isvalid=false;
                }
                else {
                    errpstock.setVisibility(View.INVISIBLE);
                }
                if (strproductdesc.length()<10){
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


    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode==100 && data!=null){
            imguri=data.getData();
            product_imgview.setImageURI(imguri);
        }
    }
}