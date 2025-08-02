
package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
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

import java.util.regex.Pattern;

public class seller_profile_manage extends AppCompatActivity {
    boolean isupdatevalid;
    Pattern val_isdigitreg = Pattern.compile("^[A-Za-z _]{1,40}$");
    //    Pattern val_isemailreg = Pattern.compile("/^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$/");
    Pattern val_isemailreg = Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_profile_manage);
        EditText txtsellername=findViewById(R.id.txtsellername);
        EditText txtsellermobilenumber=findViewById(R.id.txtmobilenumber);
        TextView txtemailaddress=findViewById(R.id.txtemailaddress);
        EditText txtselleraddress=findViewById(R.id.txtaddress);
        TextView err_txtsellername=findViewById(R.id.err_sellername);
        TextView err_txtsellermobilenumber=findViewById(R.id.err_mobilenumber);
        TextView err_txtemailaddress=findViewById(R.id.err_emailaddress);
        TextView err_txtselleraddress=findViewById(R.id.err_address);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        CardView btnsavedata=findViewById(R.id.btnsavedata);

        TextView txtstorename=findViewById(R.id.txtusername);
        TextView txtdateofbirth=findViewById(R.id.txtdateofbirth);
        TextView txtgender=findViewById(R.id.txtgender);
        TextView txtgstnumver=findViewById(R.id.txtgstnumber);
        TextView txtbankname=findViewById(R.id.txtbankname);
        TextView txtbankaccountnumber=findViewById(R.id.txtaccountnumber);
        TextView txtifsccode=findViewById(R.id.txtifsccode);
        TextView txtupiid=findViewById(R.id.txtupiid);
        TextView txtstatus=findViewById(R.id.txtstatus);
        Button btnchangepass=findViewById(R.id.btnchangepass);

        isupdatevalid=true;
        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String autosellerusername = adminlogin.getString("sellerusername", "");
        String autosellerpassword = adminlogin.getString("sellerpassword", "");
        String autosellerid = adminlogin.getString("sellerid", "");


        database.getReference().child("Sellers").child(autosellerid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_registerseller mymodelregister=snapshot.getValue(Model_registerseller.class);
                txtstorename.setText(mymodelregister.getSellerstorename());
                txtsellername.setText(mymodelregister.getSellername());
                txtsellermobilenumber.setText(mymodelregister.getSellermobilenumber());
                txtemailaddress.setText(mymodelregister.getSelleremailaddress());
                txtselleraddress.setText(mymodelregister.getSelleraddress());
                txtdateofbirth.setText(mymodelregister.getSellerdob());
                txtgender.setText(mymodelregister.getSellergender());
                txtgstnumver.setText(mymodelregister.getSellergstno());
                txtbankname.setText(mymodelregister.getSellerbankname());
                txtbankaccountnumber.setText(mymodelregister.getSelleraccountnumber());
                txtifsccode.setText(mymodelregister.getSellerifsccode());
                txtupiid.setText(mymodelregister.getSellerupiid());
                txtstatus.setText(mymodelregister.getSeller_status());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        btnchangepass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_profile_manage.this,forgotpassword.class);
                startActivity(intent);
            }
        });


//        ================================================== btnsave ======================================

        btnsavedata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                database.getReference().child("Sellers").child(autosellerid).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Model_registerseller updatemodel=snapshot.getValue(Model_registerseller.class);
                        String strsellername=txtsellername.getText().toString();
                        String strsellermobile=txtsellermobilenumber.getText().toString();
                        String strselleremail=txtemailaddress.getText().toString();
                        String strselleraddress=txtselleraddress.getText().toString();

                        isupdatevalid=profileupdatevalid(strsellername,strsellermobile,strselleremail,strselleraddress);
                        
                        if (isupdatevalid){
                            updatemodel.setSellername(strsellername);
                            updatemodel.setSelleremailaddress(strselleremail);
                            updatemodel.setSellermobilenumber(strsellermobile);
                            updatemodel.setSelleraddress(strselleraddress);
                            database.getReference().child("Sellers").child(autosellerid).setValue(updatemodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {

                                    Toast.makeText(seller_profile_manage.this, "Saved Successful", Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            });
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }

            private boolean profileupdatevalid(String strsellername, String strsellermobile, String strselleremail, String strselleraddress) {
                boolean isvalid=true;
                if(!val_isdigitreg.matcher(strsellername).matches()){
                    err_txtsellername.setVisibility(View.VISIBLE);
                    isvalid= false;
                }
                else {
                    err_txtsellername.setVisibility(View.INVISIBLE);
                }
                if (strsellermobile.length()!=10){
                    err_txtsellermobilenumber.setVisibility(View.VISIBLE);
                    isvalid= false;
                }
                else {
                    err_txtsellermobilenumber.setVisibility(View.INVISIBLE);
                }
                if(!val_isemailreg.matcher(strselleremail).matches()){
                    err_txtemailaddress.setVisibility(View.VISIBLE);
                    isvalid= false;
                }
                else {
                    err_txtemailaddress.setVisibility(View.INVISIBLE);
                }
                if (strselleraddress.length()<15){
                    err_txtselleraddress.setVisibility(View.VISIBLE);
                    isvalid= false;
                }
                else {
                    err_txtselleraddress.setVisibility(View.INVISIBLE);
                }
                return isvalid;
            }
        });
        
    }
}