package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Date;
import java.util.regex.Pattern;

public class add_administration extends AppCompatActivity {
    boolean isadmindatavalid,isalredyexist;
    Pattern val_isemailreg = Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_administration);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        EditText txtadminname=findViewById(R.id.txtadminusername);
        EditText txtadminemail=findViewById(R.id.txtadminemailid);
        EditText txtadminpassword=findViewById(R.id.txtadminpassword);
        EditText txtadminconfirmpassword=findViewById(R.id.txtadminconformpassword);
        isadmindatavalid=false;
        TextView err_txtadminname=findViewById(R.id.txtadminname_err);
        TextView err_txtadminemail=findViewById(R.id.txtadminemailid_err);
        TextView err_txtadminpassword=findViewById(R.id.txtadminpassword_err);
        TextView err_txtadminconfirmpassword=findViewById(R.id.txtadminconfirmpassword_err);
        Date date=new Date();
        Button btnadminsignin=findViewById(R.id.btnadminsignin);
        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("Progress");
        progressDialog.setCancelable(false);
        btnadminsignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String stradminname=txtadminname.getText().toString();
                String stradminemailid=txtadminemail.getText().toString();
                String stradminpassword=txtadminpassword.getText().toString();
                String stradminconfirmpassword=txtadminconfirmpassword.getText().toString();
                String stradminid="admin"+String.valueOf(date.getTime());
                isadmindatavalid=checkadmindatavalidation(stradminname,stradminemailid,stradminpassword,stradminconfirmpassword);
                if(isadmindatavalid){
                    progressDialog.show();
                    Model_admin addmodeladmin=new Model_admin(stradminid,stradminname,stradminemailid,stradminpassword);
                    database.getReference().child("admin").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                Model_admin myadminmodel=dataSnapshot.getValue(Model_admin.class);
                                if (myadminmodel.getAdminemailid().equals(addmodeladmin.getAdminemailid())){
                                    isalredyexist=true;
                                    break;
                                }
                            }
                            if (!isalredyexist){
                                database.getReference().child("admin").child(stradminid).setValue(addmodeladmin).addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        progressDialog.dismiss();
                                        if (task.isSuccessful()){
                                            Intent intent=new Intent(add_administration.this,Manage_administration_services.class);
                                            finish();

                                        }
                                    }
                                });
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

                }
                else {
                }
            }

            private boolean checkadmindatavalidation(String stradminname,String stradminemailid,String stradminpassword,String stradminconfirmpassword) {
                boolean isvalid=true;
                if (stradminname.length()<=2){
                    err_txtadminname.setVisibility(View.VISIBLE);
                    err_txtadminemail.setText("* name must hold 2 char");
                    isvalid= false;
                }
                else{
                    err_txtadminname.setVisibility(View.INVISIBLE);
                }
                if(!val_isemailreg.matcher(stradminemailid).matches()){
                    err_txtadminemail.setVisibility(View.VISIBLE);
                    err_txtadminemail.setText("* invalid email address");
                    isvalid= false;
                }
                else {
                    err_txtadminemail.setVisibility(View.INVISIBLE);
                }
                if (stradminpassword.length()<=8){
                    err_txtadminpassword.setVisibility(View.VISIBLE);
                    err_txtadminpassword.setText("* password must have atleast 8 char");
                    isvalid= false;
                }
                else{
                    err_txtadminpassword.setVisibility(View.INVISIBLE);
                }
                if (!stradminconfirmpassword.equals(stradminpassword)){
                    err_txtadminconfirmpassword.setVisibility(View.VISIBLE);
                    err_txtadminconfirmpassword.setText("* password not same");
                    isvalid= false;
                }
                else{
                    err_txtadminconfirmpassword.setVisibility(View.INVISIBLE);
                }
                return isvalid;
            }


        });
    }

}