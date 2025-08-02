package com.anghan.agrimaster;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class Category_adapter extends RecyclerView.Adapter<Category_adapter.categoryviewholder> {
    ArrayList<Model_category> arrcategorylist;
    Context context;

    FirebaseDatabase database=FirebaseDatabase.getInstance();
    public Category_adapter(ArrayList<Model_category> arrcategorylist, Context context) {
        this.arrcategorylist = arrcategorylist;
        this.context = context;
    }

    public Category_adapter() {
    }

    @NonNull
    @Override
    public categoryviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.category_sample_layout,parent,false);
        return new categoryviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull categoryviewholder holder, int position) {
        Model_category mymodelcategory=arrcategorylist.get(position);
        holder.txtcategoryname.setText(mymodelcategory.getCategoryname());
        if (mymodelcategory.getStatus().equalsIgnoreCase("Active")){
            holder.categoryapprej.setChecked(true);
        }
        else {
            holder.categoryapprej.setChecked(false);
        }
        holder.categoryapprej.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    database.getReference().child("Product_Category").child(mymodelcategory.categorydid).child("status").setValue("Active").addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {

                        }
                    });
                } else {
                    database.getReference().child("Product_Category").child(mymodelcategory.categorydid).child("status").setValue("Deactive").addOnCompleteListener(new OnCompleteListener<Void>() {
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
        return arrcategorylist.size();
    }


    class categoryviewholder extends RecyclerView.ViewHolder{
        TextView txtcategoryname;
        Switch categoryapprej;
        public categoryviewholder(@NonNull View itemView) {
            super(itemView);
            txtcategoryname=itemView.findViewById(R.id.txtcategory_name);
            categoryapprej=itemView.findViewById(R.id.categoryapprej);
        }
    }
}
