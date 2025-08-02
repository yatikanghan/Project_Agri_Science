package com.anghan.agrimaster;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class Admin_adapter extends RecyclerView.Adapter<Admin_adapter.adminviewholder> {
    ArrayList<Model_admin> arradminlist;
    Context context;

    public Admin_adapter(ArrayList<Model_admin> arradminlist, Context context) {
        this.arradminlist = arradminlist;
        this.context = context;
    }

    public Admin_adapter() {
    }

    @NonNull
    @Override
    public adminviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.admin_card_sample_layout,parent,false);
        return new adminviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull adminviewholder holder, int position) {
        Model_admin myadminmodel=arradminlist.get(position);
        holder.txtadminemail.setText(myadminmodel.getAdminemailid());
        holder.txtusername.setText(myadminmodel.getAdminname());
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        holder.btndeleteadmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                database.getReference().child("admin").child(myadminmodel.getAdminid()).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()){
                            Toast.makeText(context, "Success", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return arradminlist.size();
    }

    class adminviewholder extends RecyclerView.ViewHolder{
        TextView txtusername,txtadminemail;
        ImageView btndeleteadmin;
        public adminviewholder(@NonNull View itemView) {
            super(itemView);
            txtusername=itemView.findViewById(R.id.txtadminname);
            txtadminemail=itemView.findViewById(R.id.txtemailid);
            btndeleteadmin=itemView.findViewById(R.id.deleteadmin);
        }
    }
}
