package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class seller_login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_login);
        EditText txtsellerusername=findViewById(R.id.txtsellerusername);
        EditText txtsellerpassword=findViewById(R.id.txtsellerpassword);
        TextView err_txtusername=findViewById(R.id.err_selleremailaddress);
        TextView err_txtpassword=findViewById(R.id.err_sellerpassword);

//        ================================== login =====================================================
        CardView btnsellerlogin=findViewById(R.id.btnsellerlogin);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        btnsellerlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strsellerusername=txtsellerusername.getText().toString();
                String strsellerpassword=txtsellerpassword.getText().toString();
                if(!strsellerusername.equals("") && !strsellerpassword.equals("")){

                    err_txtusername.setVisibility(View.INVISIBLE);
                    err_txtpassword.setVisibility(View.INVISIBLE);

                    database.getReference().child("Seller_Approval_Request").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.exists()){
                                for (DataSnapshot dataSnapshot:snapshot.getChildren()){
                                    Model_registerseller mmodel_registerseller=dataSnapshot.getValue(Model_registerseller.class);
                                    if(strsellerusername.equals(mmodel_registerseller.getSelleremailaddress()) && strsellerpassword.equals(mmodel_registerseller.getSellerpassword())) {
                                        err_txtusername.setVisibility(View.INVISIBLE);
                                        err_txtpassword.setVisibility(View.INVISIBLE);
                                        if (mmodel_registerseller.getSeller_status().equals("Pending")) {
                                            Intent intent = new Intent(seller_login.this, seller_pending_approval.class);
                                            startActivity(intent);
                                            break;
                                        }
                                        if (mmodel_registerseller.getSeller_status().equals("Rejected")) {
                                            Intent intent = new Intent(seller_login.this, seller_reject_approval.class);
                                            startActivity(intent);
                                            break;
                                        }
                                        if ((mmodel_registerseller.getSeller_status().equals("Approved")) || mmodel_registerseller.getSeller_status().equals("Suspended")) {
                                                database.getReference().child("Sellers").addValueEventListener(new ValueEventListener() {
                                                    @Override
                                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                        for(DataSnapshot dataSnapshot1:snapshot.getChildren()){
                                                            Model_registerseller iseller=dataSnapshot1.getValue(Model_registerseller.class);
                                                            if (iseller.getSelleremailaddress().equals(strsellerusername) && iseller.getSellerpassword().equals(strsellerpassword)){
                                                                SharedPreferences sharedPreferences = getSharedPreferences("agriscience_seller",MODE_PRIVATE);
                                                                SharedPreferences.Editor agriscience_admin = sharedPreferences.edit();
                                                                agriscience_admin.putString("sellerusername", strsellerusername);
                                                                agriscience_admin.putString("sellerpassword",strsellerpassword);
                                                                agriscience_admin.putString("sellerid",iseller.getSeller_request_id().toString());
                                                                agriscience_admin.commit();

                                                                Intent intent=new Intent(seller_login.this,Home_Page.class);
                                                                startActivity(intent);
                                                                finish();
                                                                break;
                                                            }
                                                            else{
                                                                err_txtusername.setVisibility(View.VISIBLE);
                                                                err_txtpassword.setVisibility(View.VISIBLE);
                                                            }
                                                        }
                                                    }

                                                    @Override
                                                    public void onCancelled(@NonNull DatabaseError error) {

                                                    }
                                                });
                                        }
                                    }else {

                                        err_txtusername.setVisibility(View.VISIBLE);
                                        err_txtpassword.setVisibility(View.VISIBLE);
                                    }

                                }
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });




                }
                else{
                    if(strsellerusername.equals("")){
                        err_txtusername.setVisibility(View.VISIBLE);
                    }
                    else {
                        err_txtusername.setVisibility(View.INVISIBLE);
                    }
                    if(strsellerpassword.equals("")){
                        err_txtpassword.setVisibility(View.VISIBLE);
                    }
                    else {
                        err_txtpassword.setVisibility(View.INVISIBLE);

                    }
                }



            }
        });


//        ================================== dont have account =====================================================
        TextView btnregtologin=findViewById(R.id.logintoreg);
        btnregtologin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_login.this,seller_registration.class);
                startActivity(intent);
            }
        });

    }
}