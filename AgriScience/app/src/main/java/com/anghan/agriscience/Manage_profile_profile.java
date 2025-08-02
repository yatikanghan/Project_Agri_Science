package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Picasso;

import java.util.regex.Pattern;

public class Manage_profile_profile extends AppCompatActivity {
    ImageView profile_image;
    Uri imguri;
    boolean validate;
    Pattern val_isdigitreg = Pattern.compile("[a-zA-Z- ',]+");
    Pattern val_isupireg = Pattern.compile("^[a-zA-Z0-9]+@[a-zA-Z0-9]+$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_profile_profile);
        getSupportActionBar().hide();
        ProgressDialog dialog=new ProgressDialog(this);
        dialog.setTitle("Please Wait...");
        dialog.setMessage("upload...");
        imguri=null;
        profile_image=findViewById(R.id.edit_profile_image);
        profile_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("image/*");
                startActivityForResult(intent,100);
            }
        });
        ImageView backbtn=findViewById(R.id.backbtn);
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        ProgressDialog progressDialog=new ProgressDialog(Manage_profile_profile.this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("loading...");
        progressDialog.setCancelable(false);


        EditText txtname=findViewById(R.id.txteditusername);
        EditText txtmobile=findViewById(R.id.txteditmobile);
        EditText txtaddress=findViewById(R.id.txteditaddress);
        EditText txtupi=findViewById(R.id.txteditupiid);
        TextView erraddress=findViewById(R.id.err_address);
        TextView errmobile=findViewById(R.id.err_mobile);
        TextView errname=findViewById(R.id.err_name);
        TextView errupi=findViewById(R.id.errupi);
        Button btnedit_save=findViewById(R.id.btnedit_save);
        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        StorageReference storage= FirebaseStorage.getInstance().getReference().child("profilepic").child(mAuth.getUid().toString());
        database.getReference().child("Users").child(mAuth.getUid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    Model_User myuser=snapshot.getValue(Model_User.class);
                    txtname.setText(myuser.getStruname().toString());
                    txtmobile.setText(myuser.getStrumobile().toString());

                    try {
                        txtaddress.setText(myuser.getStraddress().toString());
                    }catch(Exception e) {
                    }
                    try{
                        Picasso.get().load(Uri.parse(myuser.getStruprofilepic().toString())).into(profile_image);
                    }
                    catch (Exception e){

                    }
                    try{
                        txtupi.setText(myuser.getStrgender());
                    }
                    catch (Exception e){

                    }

//                    ============================ btn update =================================
                    btnedit_save.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            progressDialog.show();
                            String strname=txtname.getText().toString();
                            String strmobile=txtmobile.getText().toString();
                            String straddress=txtaddress.getText().toString();
                            String strupi=txtupi.getText().toString();
                            validate=validatedata(strname,strmobile,straddress,strupi);
                            if (validate){
                                if (imguri!=null){

                                    storage.putFile(imguri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                                        @Override
                                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                            storage.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                                @Override
                                                public void onSuccess(Uri uri) {
                                                    myuser.setStruprofilepic(uri.toString());
                                                    myuser.setStraddress(straddress);
                                                    myuser.setStrumobile(strmobile);
                                                    myuser.setStruname(strname);
                                                    myuser.setStrgender(strupi);
                                                    database.getReference().child("Users").child(mAuth.getUid().toString()).setValue(myuser).addOnSuccessListener(new OnSuccessListener<Void>() {
                                                        @Override
                                                        public void onSuccess(Void unused) {
                                                            progressDialog.dismiss();
                                                            Toast.makeText(Manage_profile_profile.this, "profile updated", Toast.LENGTH_SHORT).show();
                                                            finish();
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                    });
                                }
                                else{
                                    myuser.setStraddress(straddress);
                                    myuser.setStrumobile(strmobile);
                                    myuser.setStruname(strname);
                                    myuser.setStrgender(strupi);
                                    database.getReference().child("Users").child(mAuth.getUid().toString()).setValue(myuser).addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Toast.makeText(Manage_profile_profile.this, "profile uploaded", Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                    });
                                }
                            }
                            progressDialog.dismiss();
                        }

                        private boolean validatedata(String strname, String strmobile, String straddress,String strupi) {
                            boolean isvalid=true;
                            if(!val_isdigitreg.matcher(strname).matches()){
                                errname.setVisibility(View.VISIBLE);
                                errname.setText("* In valid input");
                                isvalid= false;
                            }
                            else {
                                errname.setVisibility(View.INVISIBLE);
                            }
                            if(!val_isupireg.matcher(strupi).matches()){
                                errupi.setVisibility(View.VISIBLE);
                                errupi.setText("* In valid input");
                                isvalid= false;
                            }
                            else {
                                errupi.setVisibility(View.INVISIBLE);
                            }
                            if (strmobile.length()!=10){
                                errmobile.setVisibility(View.VISIBLE);
                                errmobile.setText("* mobile number must have 10 digit");
                                isvalid= false;
                            }
                            else {
                                errmobile.setVisibility(View.INVISIBLE);
                            }

                            if (straddress.length()<15){
                                erraddress.setVisibility(View.VISIBLE);
                                erraddress.setText("* invalid address");
                                isvalid= false;
                            }
                            else {
                                erraddress.setVisibility(View.INVISIBLE);
                            }



                            return isvalid;
                        }
                    });

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });







    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode==100 && data!=null){
            imguri=data.getData();
            Log.d("yyy",imguri.toString());
            profile_image.setImageURI(imguri);
        }
    }
}