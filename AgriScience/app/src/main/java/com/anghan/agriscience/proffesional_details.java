package com.anghan.agriscience;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class proffesional_details extends AppCompatActivity {
    TextView txtusername,txtcontactname,txtphone,txtemail,txtadd,txtdob,txtgender,txtdegree,txtoccupation,txtdesc,txtexperience;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proffesional_details);
        Intent intent=getIntent();
        String strproffessionalid=intent.getStringExtra("proffessionalid");

        txtusername=findViewById(R.id.profile_username  );
        txtcontactname=findViewById(R.id.contactname1);
        txtphone=findViewById(R.id.txtcontactphone);
        txtemail=findViewById(R.id.txtcontactemail);
        txtadd=findViewById(R.id.txtcontactadd);
        txtdob=findViewById(R.id.txtcontactdob);
        txtgender=findViewById(R.id.txtcontactgender);
        txtdegree=findViewById(R.id.txtcontactdegree);
        txtoccupation=findViewById(R.id.txtcontactoccu);
        txtdesc=findViewById(R.id.txtcontactdesc);
        txtexperience=findViewById(R.id.txtexperience);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Proffessionals").child(strproffessionalid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    Model_Proffessional myprof=snapshot.getValue(Model_Proffessional.class);
                    txtusername.setText(myprof.getProffessionalname());
                    txtcontactname.setText(myprof.getProffessionalname());
                    txtphone.setText(myprof.getProffessionalmobile());
                    txtemail.setText(myprof.getProffessionalemail());
                    txtadd.setText(myprof.getProffessionaladdress());
                    txtdob.setText(myprof.getProffessionaldob());
                    txtgender.setText(myprof.getProffessionalgender());
                    txtdegree.setText(myprof.getProffessionaldegree());
                    txtoccupation.setText(myprof.getProffessionaloccupation());
                    txtdesc.setText(myprof.getProffessionaldesc());
                    txtexperience.setText(myprof.getProffessionalexperience() +" year");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });



//        ================================ call =========================
        Button btnsupportcall=findViewById(R.id.btnsupportcall);
        btnsupportcall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mobilestr=txtphone.getText().toString();
                Intent intent1=new Intent(Intent.ACTION_CALL);
                intent1.setData(Uri.parse("tel:"+mobilestr));
                if (ActivityCompat.checkSelfPermission(proffesional_details.this, Manifest.permission.CALL_PHONE)!= PackageManager.PERMISSION_GRANTED){
                    ActivityCompat.requestPermissions(proffesional_details.this, new String[] { Manifest.permission.CALL_PHONE }, 100);
                }else {
                    startActivity(intent1);
                }
            }
        });
    }
}