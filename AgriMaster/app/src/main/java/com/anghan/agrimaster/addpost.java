package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.makeramen.roundedimageview.RoundedImageView;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;

public class addpost extends AppCompatActivity {
    Uri imguri;
    RoundedImageView post_image_picker;
    boolean validate;
    Boolean imgvalid=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addpost);
        imgvalid=false;
        post_image_picker=findViewById(R.id.postimage_picker);
        post_image_picker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(intent,100);
            }
        });

        EditText txtposttitle=findViewById(R.id.txtposttitle);
        EditText txtpostsource=findViewById(R.id.txtpostsourse);
        EditText txtpostdesc=findViewById(R.id.txtpostdesc);
        TextView errtitle=findViewById(R.id.errtitle);
        TextView errimg=findViewById(R.id.errimg);
        TextView errsource=findViewById(R.id.errsource);
        TextView errdesc=findViewById(R.id.errdesc);

        Date mdate=new Date();
        String strpostid= "p"+String.valueOf(mdate.getTime());

        ProgressDialog dialog=new ProgressDialog(this);
        dialog.setTitle("Please Wait...");
        dialog.setCancelable(false);
        dialog.setMessage("loading...");

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        StorageReference storage=FirebaseStorage.getInstance().getReference().child("Post_Images").child(strpostid);
        Button btnaddpost=findViewById(R.id.btnaddpost);
        btnaddpost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strposttitle1 = txtposttitle.getText().toString();
                String strpostdate2 = getcurrentdate();
                String strpostsource3 = txtpostsource.getText().toString();
                String strpostdesc4 = txtpostdesc.getText().toString();
                validate=validatedata(strposttitle1,String.valueOf(imguri),strpostsource3,strpostdesc4);
                if (validate){
                    dialog.show();
                    storage.putFile(imguri).addOnCompleteListener(new OnCompleteListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<UploadTask.TaskSnapshot> task) {
                            Toast.makeText(addpost.this, "image uploaded", Toast.LENGTH_SHORT).show();
                            storage.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                @Override
                                public void onSuccess(Uri uri) {
                                    String strposttitle = txtposttitle.getText().toString();
                                    String strpostdate = getcurrentdate();
                                    String strpostsource = txtpostsource.getText().toString();
                                    String strpostdesc = txtpostdesc.getText().toString();
                                    final String strpostimageurl = uri.toString();
                                    Comment_model comment_model = new Comment_model();
                                    Like_model like_model = new Like_model();
                                    Model_post mypostmodel = new Model_post(strpostid, strposttitle, strpostimageurl, strpostdate, strpostsource, strpostdesc,"Active", like_model, comment_model);
                                    database.getReference().child("Posts").child(strpostid).setValue(mypostmodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()) {

                                                Toast.makeText(addpost.this, "Post Success fully added", Toast.LENGTH_SHORT).show();
                                                finish();
                                            }
                                            dialog.dismiss();
                                        }
                                    });
                                }
                            });

                        }
                    });
                }


            }

            private boolean validatedata(String strposttitle1, String strimg, String strpostsource3, String strpostdesc4) {
                boolean isvalid=true;
                if (strposttitle1.length()<3){
                    errtitle.setVisibility(View.VISIBLE);
                    errtitle.setText("*it must hold min 3 char");
                    isvalid=false;
                }
                else {
                    errtitle.setVisibility(View.INVISIBLE);
                }
                if (!imgvalid){
                    errimg.setVisibility(View.VISIBLE);
                    errimg.setText("*image not found");
                    isvalid=false;
                }else {
                    errimg.setVisibility(View.INVISIBLE);
                }

                if (strpostsource3.length()<=2){
                    errsource.setVisibility(View.VISIBLE);
                    errsource.setText("*it can hold min 2 char");
                    isvalid=false;
                }
                else {
                    errsource.setVisibility(View.INVISIBLE);
                }
                if (strpostdesc4.length()<10){
                    errdesc.setVisibility(View.VISIBLE);
                    errdesc.setText("*it can hold min 10 char");
                    isvalid=false;
                }
                else{
                    errdesc.setVisibility(View.INVISIBLE);
                }
                return isvalid;
            }
        });

    }


    public String getcurrentdate(){
        DateFormat Date = DateFormat.getDateInstance();
        Calendar cals = Calendar.getInstance();
        String currentDate = Date.format(cals.getTime());
        return currentDate;
    }
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode==100 && data!=null){
            imgvalid=true;
            imguri=data.getData();
            post_image_picker.setImageURI(imguri);
        }
    }
}