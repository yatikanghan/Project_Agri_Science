package com.anghan.agriseller;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Calendar;
import java.util.Date;
import java.util.regex.Pattern;

public class seller_registration extends AppCompatActivity {
    String dateofbirth;
    Pattern val_isdigitreg = Pattern.compile("[a-zA-Z- ',]+");
    //    Pattern val_isemailreg = Pattern.compile("/^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$/");
    Pattern val_isemailreg = Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");
    Pattern val_isupireg = Pattern.compile("^[a-zA-Z0-9]+@[a-zA-Z0-9]+$");
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_registration);
        dateofbirth=null;
        Button txtdobdatepicker = findViewById(R.id.txtdobdatepicker);
        EditText txtstorename=findViewById(R.id.txtstorename);
        EditText txtsellername=findViewById(R.id.txtsellername);
        EditText txtmobilenumber=findViewById(R.id.txtmobilenumber);
        EditText txtemailaddress=findViewById(R.id.txtemailaddress);
        EditText txtpassword=findViewById(R.id.txtpassword);
        EditText txtconfirmpassword=findViewById(R.id.txtconfirmpassword);
        EditText txtaddress=findViewById(R.id.txtaddress);
        EditText txtgstnumber=findViewById(R.id.txtgstinnumber);
        EditText txtbankname=findViewById(R.id.txtbankname);
        EditText txtaccountnumber=findViewById(R.id.txtaccountnumber);
        EditText txtifsccode=findViewById(R.id.txtifsccode);
        EditText txtupiid=findViewById(R.id.txtupiid);
        RadioButton rdomale=findViewById(R.id.rdomale);
        RadioButton rdofemale=findViewById(R.id.rdofemale);

        TextView err_storename=findViewById(R.id.err_storename);
        TextView err_sellername=findViewById(R.id.err_sellername);
        TextView err_mobilenumber=findViewById(R.id.err_mobilenumber);
        TextView err_emailaddress=findViewById(R.id.err_emailaddress);
        TextView err_password=findViewById(R.id.err_password);
        TextView err_confirmpassword=findViewById(R.id.err_confirmpassword);
        TextView err_address=findViewById(R.id.err_address);
        TextView err_dateofbirth=findViewById(R.id.err_dateofbirth);
        TextView err_gstnumber=findViewById(R.id.err_gstnumber);
        TextView err_bankname=findViewById(R.id.err_bankname);
        TextView err_accountnumber=findViewById(R.id.err_accountnumber);
        TextView err_ifsccode=findViewById(R.id.err_ifsccode);
        TextView err_upiid=findViewById(R.id.err_upiid);


//   ------------------------------------------------ Alredy Register ----------------------------------------------
        TextView btnregtologin=findViewById(R.id.btnregtologin);
        btnregtologin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(seller_registration.this,seller_login.class);
                startActivity(intent);
            }
        });



//   ------------------------------------------------ date picker ----------------------------------------------
        txtdobdatepicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar mycalender = Calendar.getInstance();
                int year = mycalender.get(Calendar.YEAR);
                int month = mycalender.get(Calendar.MONTH);
                int dayOfMonth = mycalender.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(seller_registration.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                dateofbirth=day + "/" + (month + 1) + "/" + year;
                                txtdobdatepicker.setText(dateofbirth);
                            }
                        }, year-18, month, dayOfMonth);
                mycalender.add(Calendar.YEAR,-18);
                datePickerDialog.getDatePicker().setMaxDate(mycalender.getTimeInMillis());
                datePickerDialog.show();

            }
        });

//     -------------------------------------------- register btn ------------------------------------------
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        CardView btnapplyforseller=findViewById(R.id.btnapplyforseller);
        Date mdate=new Date();

        btnapplyforseller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String str_seller_request_id= "requestseller"+String.valueOf(mdate.getTime());
                String strstorename=txtstorename.getText().toString();
                String strsellername=txtsellername.getText().toString();
                String strmobilenumber=txtmobilenumber.getText().toString();
                String stremailaddress=txtemailaddress.getText().toString();
                String strpassword=txtpassword.getText().toString();
                String strconfirmpassword=txtconfirmpassword.getText().toString();
                String straddress=txtaddress.getText().toString();
                String strdateofbirth=txtdobdatepicker.getText().toString();
                String strgender;
                if(rdomale.isChecked()){
                    strgender="Male";
                }else {
                    strgender="Female";
                }
                String strgstnumber=txtgstnumber.getText().toString();
                String strbankname=txtbankname.getText().toString();
                String straccountnumber=txtaccountnumber.getText().toString();
                String strifsccode=txtifsccode.getText().toString();
                String strupiid=txtupiid.getText().toString();

                Boolean isinputsellervalidate=validateinputreqseller(str_seller_request_id,strstorename,strsellername,strmobilenumber,stremailaddress,strpassword,strconfirmpassword,straddress,strdateofbirth,strgender,strgstnumber,strbankname,straccountnumber,strifsccode,strupiid);
                if (isinputsellervalidate){
                    Model_registerseller registerseller=new Model_registerseller(str_seller_request_id,strstorename,strsellername,strmobilenumber,stremailaddress,strpassword,straddress,strdateofbirth,strgender,strgstnumber,strbankname,straccountnumber,strifsccode,strupiid);
                    database.getReference().child("Seller_Approval_Request").child(str_seller_request_id).addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (!snapshot.exists()){
                                database.getReference().child("Seller_Approval_Request").child(str_seller_request_id).setValue(registerseller).addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        if (task.isSuccessful()){
                                            Toast.makeText(seller_registration.this, "Succcess", Toast.LENGTH_SHORT).show();
                                            Intent intent=new Intent(seller_registration.this,seller_login.class);
                                            startActivity(intent);
                                            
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
            }


//     ======================================= input validating function ===========================================

            private Boolean validateinputreqseller(String str_seller_request_id, String strstorename, String strsellername, String strmobilenumber, String stremailaddress, String strpassword, String strconfirmpassword, String straddress, String strdateofbirth, String strgender, String strgstnumber, String strbankname, String straccountnumber, String strifsccode, String strupiid) {
                boolean isvalid=true;
                if (strstorename.length()<4){
                    err_storename.setVisibility(View.VISIBLE);
                    err_storename.setText("* storename can hold min 4 char");
                    isvalid= false;
                }
                else {
                    err_storename.setVisibility(View.INVISIBLE);
                }
                if(!val_isdigitreg.matcher(strsellername).matches()){
                    err_sellername.setVisibility(View.VISIBLE);
                    err_sellername.setText("* seller name can not contain digit");
                    isvalid= false;
                }
                else {
                    err_sellername.setVisibility(View.INVISIBLE);
                }
                if (strmobilenumber.length()!=10){
                    err_mobilenumber.setVisibility(View.VISIBLE);
                    err_mobilenumber.setText("* mobile number must have 10 digit");
                    isvalid= false;
                }
                else {
                    err_mobilenumber.setVisibility(View.INVISIBLE);
                }
                if(!val_isemailreg.matcher(stremailaddress).matches()){
                    err_emailaddress.setVisibility(View.VISIBLE);
                    err_emailaddress.setText("* invalid email address");
                    isvalid= false;
                }
                else {
                    err_emailaddress.setVisibility(View.INVISIBLE);
                }
                if(strpassword.length()<8){
                    err_password.setVisibility(View.VISIBLE);
                    err_password.setText("* password can hold atleast 8 char");
                    isvalid= false;
                }
                else {
                    err_password.setVisibility(View.INVISIBLE);
                }
                if (!strconfirmpassword.equals(strpassword)){
                    err_confirmpassword.setVisibility(View.VISIBLE);
                    err_confirmpassword.setText("* password can not same");
                    isvalid= false;
                }
                else {
                    err_confirmpassword.setVisibility(View.INVISIBLE);
                }
                if (straddress.length()<15){
                    err_address.setVisibility(View.VISIBLE);
                    err_address.setText("* address must hold at least 15 char");
                    isvalid= false;
                }
                else {
                    err_address.setVisibility(View.INVISIBLE);
                }
                if (dateofbirth==null){
                    err_dateofbirth.setVisibility(View.VISIBLE);
                    err_dateofbirth.setText("* invalid date of birth");
                    isvalid=false;
                    Toast.makeText(seller_registration.this, txtdobdatepicker.getText().toString(), Toast.LENGTH_SHORT).show();
                }
                else {
                    err_dateofbirth.setVisibility(View.INVISIBLE);
                }
                if (strgstnumber.length()!=15){
                    err_gstnumber.setVisibility(View.VISIBLE);
                    err_gstnumber.setText("* gst number must hold 15 char");
                    isvalid= false;
                }
                else {
                    err_gstnumber.setVisibility(View.INVISIBLE);
                }
                if (straccountnumber.length()<5){
                    err_accountnumber.setVisibility(View.VISIBLE);
                    err_accountnumber.setText("* A/C number must have atleast 5 digit");
                    isvalid= false;
                }
                else {
                    err_accountnumber.setVisibility(View.INVISIBLE);
                }
                if(!val_isdigitreg.matcher(strbankname).matches()){
                    err_bankname.setVisibility(View.VISIBLE);
                    err_bankname.setText("* invalid bank name");
                    isvalid= false;
                }
                else {
                    err_bankname.setVisibility(View.INVISIBLE);
                }
                if (strifsccode.length()!=11){
                    err_ifsccode.setVisibility(View.VISIBLE);
                    err_ifsccode.setText("* ifsc code must be 11 char");
                    isvalid= false;
                }
                else {
                    err_ifsccode.setVisibility(View.INVISIBLE);
                }
                if(!val_isupireg.matcher(strupiid).matches()){
                    err_upiid.setVisibility(View.VISIBLE);
                    err_upiid.setText("* invalid upi id");
                    isvalid= false;
                }
                else {
                    err_upiid.setVisibility(View.INVISIBLE);
                }


                return isvalid;
            }


        });
    }
}