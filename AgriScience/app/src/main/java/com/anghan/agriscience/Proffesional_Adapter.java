package com.anghan.agriscience;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Proffesional_Adapter extends RecyclerView.Adapter<Proffesional_Adapter.profviewholder>{
    ArrayList<Model_Proffessional> arrproflist;
    Context context;

    public Proffesional_Adapter(ArrayList<Model_Proffessional> arrproflist, Context context) {
        this.arrproflist = arrproflist;
        this.context = context;
    }

    @NonNull
    @Override
    public profviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.proffessional_sample_layout,parent,false);
        return new profviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull profviewholder holder, int position) {
        Model_Proffessional myproffessional=arrproflist.get(position);
        holder.txtprofname.setText(myproffessional.getProffessionalname());
        holder.txtprofmobile.setText(myproffessional.getProffessionalmobile());
        holder.txtprofoccupation.setText(myproffessional.getProffessionaloccupation());
        holder.maincard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context,proffesional_details.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("proffessionalid",myproffessional.getProffessionalid());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrproflist.size();
    }

    class profviewholder extends RecyclerView.ViewHolder {
        TextView txtprofname,txtprofoccupation,txtprofmobile;
        CardView maincard;
        public profviewholder(@NonNull View itemView) {
            super(itemView);
            maincard=itemView.findViewById(R.id.prof_main_card);
            txtprofname=itemView.findViewById(R.id.txtproffessionalname);
            txtprofoccupation=itemView.findViewById(R.id.txtproffessionaloccupation);
            txtprofmobile=itemView.findViewById(R.id.txtproffessionalmobilenumber);
        }
    }
}
