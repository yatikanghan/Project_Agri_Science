package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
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

public class admin_signin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_signin);

        FirebaseDatabase database=FirebaseDatabase.getInstance();



//        ------------------------------------ alredy login -------------------------------------------



//        ----------------------------------------- login ---------------------------------------------

        EditText txtadminusername=findViewById(R.id.txtadminusername);
        EditText txtadminpassword=findViewById(R.id.txtadminpassword);
        Button btnadminsignin=findViewById(R.id.btnadminsignin);
        TextView txtusername_err=findViewById(R.id.txtusername_err);
        TextView txtpassword_err=findViewById(R.id.txtpassword_err);


        btnadminsignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String stradminusername=txtadminusername.getText().toString();
                String stradminpassword=txtadminpassword.getText().toString();
                if(!stradminusername.equals("") && !stradminpassword.equals("")){

                    txtusername_err.setVisibility(View.INVISIBLE);
                    txtpassword_err.setVisibility(View.INVISIBLE);
                    database.getReference().child("admin").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot dataSnapshot:snapshot.getChildren()){

                                Model_admin modelAdmin=dataSnapshot.getValue(Model_admin.class);
                                if(stradminusername.equals(modelAdmin.getAdminemailid()) && stradminpassword.equals(modelAdmin.getAdminpassword())){
                                    SharedPreferences sharedPreferences = getSharedPreferences("agriscience_admin",MODE_PRIVATE);
                                    SharedPreferences.Editor agriscience_admin = sharedPreferences.edit();
                                    agriscience_admin.putString("adminusername", stradminusername);
                                    agriscience_admin.putString("adminpassword",stradminpassword);
                                    agriscience_admin.commit();

                                    Intent intent=new Intent(admin_signin.this,MainActivity.class);
                                    startActivity(intent);
                                    finish();
                                    break;

                                }
                                else {
                                    txtusername_err.setVisibility(View.VISIBLE);
                                    txtpassword_err.setVisibility(View.VISIBLE);
                                }
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                else{
                    if(stradminusername.equals("")){
                        txtusername_err.setVisibility(View.VISIBLE);
                    }
                    else {
                        txtusername_err.setVisibility(View.INVISIBLE);
                    }
                    if(stradminpassword.equals("")){
                        txtpassword_err.setVisibility(View.VISIBLE);
                    }
                    else {
                        txtpassword_err.setVisibility(View.INVISIBLE);

                    }
                }
            }
        });




    }


}