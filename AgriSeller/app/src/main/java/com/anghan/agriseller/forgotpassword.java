package com.anghan.agriseller;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.w3c.dom.Text;

public class forgotpassword extends AppCompatActivity {
    Model_registerseller Myseller;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgotpassword);

        SharedPreferences adminlogin = getSharedPreferences("agriscience_seller", MODE_PRIVATE);
        String strsellerid = adminlogin.getString("sellerid", "");


        Button btnsubmit=findViewById(R.id.btnforgot);
        EditText oldpass=findViewById(R.id.txtoldpass);
        EditText newpass=findViewById(R.id.txtpass);
        EditText conpass=findViewById(R.id.txtconfirmpass);
        TextView errpass=findViewById(R.id.errpass);
        TextView errconpass=findViewById(R.id.errconpass);
        TextView erroldpass=findViewById(R.id.erroldpass);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Sellers").child(strsellerid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Myseller=snapshot.getValue(Model_registerseller.class);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        btnsubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String stroldpass=oldpass.getText().toString();
                String strnewpass=newpass.getText().toString();
                String strconpass=conpass.getText().toString();
                if (strconpass.equals(strnewpass)){
                    errconpass.setVisibility(View.INVISIBLE);
                    if (Myseller.getSellerpassword().equals(stroldpass)){

                        erroldpass.setVisibility(View.INVISIBLE);
                        database.getReference().child("Sellers").child(strsellerid).child("sellerpassword").setValue(strnewpass).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                database.getReference().child("Seller_Approval_Request").child(strsellerid).child("sellerpassword").setValue(strnewpass).addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        Toast.makeText(forgotpassword.this, "Password Change Successfully", Toast.LENGTH_SHORT).show();
                                        finish();
                                    }
                                });

                            }
                        });
                    }
                    else {
                        erroldpass.setVisibility(View.VISIBLE);
                    }
                }
                else {
                    errconpass.setVisibility(View.VISIBLE);
                }

            }
        });


    }
}