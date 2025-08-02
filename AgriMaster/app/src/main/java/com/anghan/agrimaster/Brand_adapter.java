package com.anghan.agrimaster;

import android.content.Context;
import android.content.DialogInterface;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class Brand_adapter extends RecyclerView.Adapter<Brand_adapter.brandviewholder> {
    ArrayList<Model_brand> arrbrandlist;
    Context context;
    FirebaseDatabase database =FirebaseDatabase.getInstance();
    public Brand_adapter(ArrayList<Model_brand> arrbrandlist, Context context) {
        this.arrbrandlist = arrbrandlist;
        this.context = context;
    }

    public Brand_adapter() {
    }

    @NonNull
    @Override
    public brandviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.brand_sample_layout,parent,false);
        return new brandviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull brandviewholder holder, int position) {
        Model_brand mymodelbrand=arrbrandlist.get(position);
        holder.txtbrandname.setText(mymodelbrand.getBrandname());
        if (mymodelbrand.getStatus().equalsIgnoreCase("Active")){
            holder.brandapprej.setChecked(true);
        }
        else {
            holder.brandapprej.setChecked(false);
        }
        holder.brandapprej.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    database.getReference().child("Product_Brand").child(mymodelbrand.getBrandid()).child("status").setValue("Active").addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {

                        }
                    });
                } else {
                    database.getReference().child("Product_Brand").child(mymodelbrand.getBrandid()).child("status").setValue("Deactive").addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {

                        }
                    });
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrbrandlist.size();
    }

    class brandviewholder extends RecyclerView.ViewHolder{
        TextView txtbrandname;
        CardView maincard;
        Switch brandapprej;
        public brandviewholder(@NonNull View itemView) {
            super(itemView);
            txtbrandname=itemView.findViewById(R.id.txtbrand_name);
            brandapprej=itemView.findViewById(R.id.brandapprej);
            maincard=itemView.findViewById(R.id.maincard);
        }
    }
}
