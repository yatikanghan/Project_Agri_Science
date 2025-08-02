package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.Date;
import java.util.regex.Pattern;

public class
Add_Professional extends AppCompatActivity {
    String dateofbirth;
    boolean isprofdatavalid;
    Pattern val_isdigitreg = Pattern.compile("[a-zA-Z- ',]+");
    //    Pattern val_isemailreg = Pattern.compile("/^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$/");
    Pattern val_isemailreg = Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_professional);



//        ======================== date ============================
        dateofbirth=null;
        Button txtdobdatepicker = findViewById(R.id.txtdobdatepicker);
        txtdobdatepicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar mycalender = Calendar.getInstance();
                int year = mycalender.get(Calendar.YEAR);
                int month = mycalender.get(Calendar.MONTH);
                int dayOfMonth = mycalender.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(Add_Professional.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                dateofbirth=day + "/" + (month + 1) + "/" + year;
                                txtdobdatepicker.setText(dateofbirth);
                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });


//        ========================================== form ==================================

        EditText txtprofname=findViewById(R.id.txtproffessionalname);
        EditText txtprofmobile=findViewById(R.id.txtmobilenumber);
        EditText txtprofemail=findViewById(R.id.txtemailaddress);
        EditText txtprofaddress=findViewById(R.id.txtaddress);
        EditText txtprofdegree=findViewById(R.id.txtproffessionaldegree);
        EditText txtprofoccupation=findViewById(R.id.txtoccupation);
        EditText txtprofdesc=findViewById(R.id.txtdescription);
        EditText txtprofexperience=findViewById(R.id.txtexperience);
        RadioButton rdomale=findViewById(R.id.rdomale);

        TextView err_profname=findViewById(R.id.err_proffessionalname);
        TextView err_profmobile=findViewById(R.id.err_mobilenumber);
        TextView err_profemail=findViewById(R.id.err_emailaddress);
        TextView err_profaddress=findViewById(R.id.err_address);
        TextView err_profdateofbirth=findViewById(R.id.err_dateofbirth);
        TextView err_profdegree=findViewById(R.id.err_proffessionaldegree);
        TextView err_profoccupation=findViewById(R.id.err_occupation);
        TextView err_profdesc=findViewById(R.id.err_description);
        TextView err_profexperience=findViewById(R.id.err_experience);
        Date date=new Date();
        CardView btnaddproffessional=findViewById(R.id.btnaddproffessional);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        ProgressDialog progressDialog=new ProgressDialog(Add_Professional.this);
        progressDialog.setTitle("Please wait ...");
        progressDialog.setMessage("progress");
        progressDialog.setCancelable(false);


        btnaddproffessional.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String strprofid="prof"+String.valueOf(date.getTime());
                String strprofname=txtprofname.getText().toString();
                String strprofmobile=txtprofmobile.getText().toString();
                String strprofemail=txtprofemail.getText().toString();
                String strprofaddress=txtprofaddress.getText().toString();
                String strprofdegree=txtprofdegree.getText().toString();
                String strprofoccupation=txtprofoccupation.getText().toString();
                String strprofdesc=txtprofdesc.getText().toString();
                String strprofexperience=txtprofexperience.getText().toString();
                String strprofdob=dateofbirth;
                String strprofgender;
                if (rdomale.isChecked()){
                    strprofgender="Male";
                }
                else {
                    strprofgender="Female";
                }
                if (strprofexperience.equals("")){
                    strprofexperience="100";
                }
                isprofdatavalid=validatedata(strprofname,strprofmobile,strprofemail,strprofaddress,strprofdegree,strprofoccupation,strprofdesc,strprofexperience,strprofdob);
                if (isprofdatavalid){
                    progressDialog.show();
                    Model_Proffessional myproffessional=new Model_Proffessional(strprofid,strprofname,strprofmobile,strprofemail,strprofaddress,strprofdob,strprofgender,strprofdegree,strprofoccupation,strprofdesc,strprofexperience);
                    database.getReference().child("Proffessionals").child(strprofid).setValue(myproffessional).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            progressDialog.dismiss();
                            Toast.makeText(Add_Professional.this, "Successfull", Toast.LENGTH_SHORT).show();
                            finish();
                        }
                    });
                }
                else {
                    Toast.makeText(Add_Professional.this, "issue", Toast.LENGTH_SHORT).show();
                }
            }

            private boolean validatedata(String strprofname, String strprofmobile, String strprofemail, String strprofaddress, String strprofdegree, String strprofoccupation, String strprofdesc, String strprofexperience, String strprofdob) {
                boolean isvalid=true;

                if(!val_isdigitreg.matcher(strprofname).matches()){
                    err_profname.setVisibility(View.VISIBLE);
                    err_profname.setText("* invalid name");
                    isvalid= false;
                }
                else {
                    err_profname.setVisibility(View.INVISIBLE);
                }
                if (strprofmobile.length()!=10){
                    err_profmobile.setVisibility(View.VISIBLE);
                    err_profmobile.setText("* mobile number must have 10 digit");
                    isvalid= false;
                }
                else {
                    err_profmobile.setVisibility(View.INVISIBLE);
                }
                if(!val_isemailreg.matcher(strprofemail).matches()){
                    err_profemail.setVisibility(View.VISIBLE);
                    err_profemail.setText("* invalid email address");
                    isvalid= false;
                }
                else {
                    err_profemail.setVisibility(View.INVISIBLE);
                }
                if (strprofaddress.length()<15){
                    err_profaddress.setVisibility(View.VISIBLE);
                    err_profaddress.setText("* address must have min 15 char");
                    isvalid= false;
                }
                else {
                    err_profaddress.setVisibility(View.INVISIBLE);
                }
                if (strprofdegree.length()<1){
                    err_profdegree.setVisibility(View.VISIBLE);
                    err_profdegree.setText("* invalid degree");
                    isvalid= false;
                }
                else {
                    err_profdegree.setVisibility(View.INVISIBLE);
                }
                if (strprofoccupation.length()<=1){
                    err_profoccupation.setVisibility(View.VISIBLE);
                    err_profoccupation.setText("* invalid Occupation");
                    isvalid= false;
                }
                else {
                    err_profoccupation.setVisibility(View.INVISIBLE);
                }
                if (strprofdesc.length()<=10){
                    err_profdesc.setVisibility(View.VISIBLE);
                    err_profdesc.setText("* Description must have at least 10 char");
                    isvalid= false;
                }
                else {
                    err_profdesc.setVisibility(View.INVISIBLE);
                }
                if ((Integer.parseInt(strprofexperience)<0) || (Integer.parseInt(strprofexperience)>70)){
                    err_profexperience.setVisibility(View.VISIBLE);
                    err_profexperience.setText("* experience must in 0 to 70 years ");
                    isvalid= false;
                }
                else {
                    err_profexperience.setVisibility(View.INVISIBLE);
                }
                if (strprofdob==null){
                    err_profdateofbirth.setVisibility(View.VISIBLE);
                    err_profdateofbirth.setText("* invalid date of birth");
                    isvalid=false;
                    
                }
                else {
                    err_profdateofbirth.setVisibility(View.INVISIBLE);
                }
                return isvalid;

            }
        });




    }

}