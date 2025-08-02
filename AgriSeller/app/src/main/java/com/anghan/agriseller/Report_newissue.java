package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Report_newissue extends AppCompatActivity {
    boolean isissueisvalid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_newissue);
        Spinner txtissuetype = findViewById(R.id.spinnerproductbrand);
        String[] arrissuetype = new String[]{"Account", "Seller", "Order", "Product","Payment", "Payment"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, arrissuetype);
        txtissuetype.setAdapter(adapter);
        isissueisvalid = true;


        EditText txtissuetitle = findViewById(R.id.txtviewissuetitle);
        EditText txtissuedesc = findViewById(R.id.txt_issuedesc);
        TextView err_issuetitle = findViewById(R.id.err_txtissuetitle);
        TextView err_issuedesc = findViewById(R.id.err_txtsupportdesc);
        Button btnreportissue = findViewById(R.id.btnreportissue);
        Date date=new Date();
        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String autosellerusername = adminlogin.getString("sellerusername", "");
        String autosellerpassword = adminlogin.getString("sellerpassword", "");
        String strsellerid = adminlogin.getString("sellerid", "");
        ProgressDialog progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Please wait...");
        progressDialog.setMessage("Progress");
        progressDialog.setCancelable(false);
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        btnreportissue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String strsupportid="issue_"+String.valueOf(date.getTime());
                String strissuetype = txtissuetype.getSelectedItem().toString();
                String strissuetitle = txtissuetitle.getText().toString();
                String strissuedesc = txtissuedesc.getText().toString();

                isissueisvalid = isvalidatedata(strissuetype, strissuetitle, strissuedesc);
                if (isissueisvalid){
                    progressDialog.show();
                    Date date = new Date();
                    String modifiedDate= new SimpleDateFormat("dd-mm-yyyy").format(date);
                    Model_sellersupport mysellersupport=new Model_sellersupport(strsupportid,strsellerid,strissuetype,strissuetitle,strissuedesc,modifiedDate);
                    database.getReference().child("Seller_Support").child(strsupportid).setValue(mysellersupport).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            progressDialog.dismiss();
                            if (task.isSuccessful()){
                                Toast.makeText(Report_newissue.this, "Reported Successfuly", Toast.LENGTH_SHORT).show();
                               finish();
                            }
                        }
                    });
                }

            }

            private boolean isvalidatedata(String strissuetype, String strissuetitle, String strissuedesc) {
                boolean isvalid = true;
                if (strissuetitle.length() < 3) {
                    err_issuetitle.setVisibility(View.VISIBLE);
                    isvalid=false;
                } else {
                    err_issuetitle.setVisibility(View.INVISIBLE);
                }
                if (strissuedesc.length()<5){
                    err_issuedesc.setVisibility(View.VISIBLE);
                    isvalid=false;
                }
                else {
                    err_issuedesc.setVisibility(View.INVISIBLE);
                }
                return isvalid;
            }
        });


    }
}