package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

public class User_detail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_detail);
        Intent intent=getIntent();
        String struserid=intent.getStringExtra("struserid");

        ImageView userprofilepic=findViewById(R.id.edit_profile_image);
        TextView txtusername=findViewById(R.id.txtusername);
        TextView txtmobilenumber=findViewById(R.id.txtmobilenumber);
        TextView txtemailaddress=findViewById(R.id.txtemailaddress);
        TextView txtaddress=findViewById(R.id.txtaddress);
        TextView txtdateofbirth=findViewById(R.id.txtdateofbirth);
        TextView txtgender=findViewById(R.id.txtgender);
        TextView txtuserid=findViewById(R.id.txtuserid);
//        Button btnremoveuser=findViewById(R.id.btnremoveuser);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Users").child(struserid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_User myusermodel=snapshot.getValue(Model_User.class);
                try{
                   txtuserid.setText(myusermodel.getStruid());
                }
                catch (Exception e){

                }
                try{
                    txtusername.setText(myusermodel.getStruname());
                }
                catch (Exception e){

                }
                try{
                   txtmobilenumber.setText(myusermodel.getStrumobile());
                }
                catch (Exception e){

                }
                try{
                   txtemailaddress.setText(myusermodel.getStrusername());
                }
                catch (Exception e){

                }
                try {
                    Picasso.get().load(myusermodel.getStruprofilepic().toString()).into(userprofilepic);
                }
                catch (Exception e){

                }
                try{
                    txtaddress.setText(myusermodel.getStraddress());
                }
                catch (Exception e){

                }
                try{
                    txtdateofbirth.setText(myusermodel.getStrdateofbirth());
                }
                catch (Exception e){

                }
                try{
                    txtgender.setText(myusermodel.getStrgender());
                }
                catch (Exception e){

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}