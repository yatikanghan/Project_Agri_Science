package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class seller_issue_detail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_issue_detail);
        TextView txtissuedetailtitle=findViewById(R.id.txtissuedetailtitle);
        TextView txtissuedetaildate=findViewById(R.id.txtissuedetaildate);
        TextView txtissuedetailstatus=findViewById(R.id.txtissuedetailstatus);
        TextView txtissuedetailtype=findViewById(R.id.txtissuedetailtype);
        TextView txtissuedetaildesc=findViewById(R.id.txtissuedetaildesc);

        TextView txtissuedetailseller=findViewById(R.id.txtissuedetailseller);
        TextView txtissuedetailemail=findViewById(R.id.txtissuedetailemail);
        TextView txtissuedetailsellerphoneno=findViewById(R.id.txtissuedetailsellerphoneno);
        Button btndeleteissue=findViewById(R.id.btndeleteissue);
        Button btnsolveissue=findViewById(R.id.btnsolveissue);

        Intent intent=getIntent();
        String strissueid=intent.getStringExtra("strissueid");

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Seller_Support").child(strissueid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_sellersupport mysellersupport=snapshot.getValue(Model_sellersupport.class);
                txtissuedetailtitle.setText(mysellersupport.getIssue_title());
                txtissuedetaildate.setText(mysellersupport.getReportdate());
                txtissuedetaildesc.setText(mysellersupport.getIssue_desc());
                txtissuedetailstatus.setText(mysellersupport.getIssue_status());
                txtissuedetailtype.setText(mysellersupport.getIssue_type());
                database.getReference().child("Sellers").child(mysellersupport.getSeller_id()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Model_registerseller modelseller=snapshot.getValue(Model_registerseller.class);
                        txtissuedetailseller.setText(modelseller.getSellername());
                        txtissuedetailemail.setText(modelseller.getSelleremailaddress());
                        txtissuedetailsellerphoneno.setText(modelseller.getSellermobilenumber());

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        btndeleteissue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(seller_issue_detail.this);
                builder.setTitle("Delete Issue");
                builder.setMessage("Are you sure ?");
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        database.getReference().child("Seller_Support").child(strissueid).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if(task.isSuccessful()){
                                    Intent intent1=new Intent(seller_issue_detail.this,Manage_seller_support.class);
                                    startActivity(intent1);
                                    finish();
                                }
                            }
                        });
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog dialog= builder.create();
                dialog.show();
            }
        });
        btnsolveissue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(seller_issue_detail.this);
                builder.setTitle("Solved Issue");
                builder.setMessage("Are you sure ?");
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        database.getReference().child("Seller_Support").child(strissueid).child("issue_status").setValue("Solved").addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                Intent intent1=new Intent(seller_issue_detail.this,Manage_seller_services.class);
                                startActivity(intent1);
                                finish();
                            }
                        });
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog alertDialog= builder.create();
                alertDialog.show();
            }
        });

    }
}