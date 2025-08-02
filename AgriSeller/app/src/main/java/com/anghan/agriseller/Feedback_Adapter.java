package com.anghan.agriseller;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Feedback_Adapter extends RecyclerView.Adapter<Feedback_Adapter.feedviewholder> {
    ArrayList<Model_Feedback> arrfeedmodellist;
    Context context;

    public Feedback_Adapter(ArrayList<Model_Feedback> arrfeedmodellist, Context context) {
        this.arrfeedmodellist = arrfeedmodellist;
        this.context = context;
    }

    public Feedback_Adapter() {
    }

    @NonNull
    @Override
    public feedviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.feedback_card_sample_layout,parent,false);
        return new feedviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull feedviewholder holder, int position) {
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        Model_Feedback myfeedback=arrfeedmodellist.get(position);

        database.getReference().child("Sellers").child(myfeedback.getStruserid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_registerseller myseller=snapshot.getValue(Model_registerseller.class);
                holder.txtfeedusername.setText(myseller.getSellername());
                holder.txtfeeddate.setText(myfeedback.getStrfeeddate());
                holder.txtfeeddesc.setText(myfeedback.getStrreview());
                holder.feedratingbar.setRating(Float.parseFloat(myfeedback.getStrratingstar()));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }

    @Override
    public int getItemCount() {
        return arrfeedmodellist.size();
    }

    class feedviewholder extends RecyclerView.ViewHolder{
        TextView txtfeedusername,txtfeeddate,txtfeeddesc;
        ImageView feedprofilepic;
        RatingBar feedratingbar;
        public feedviewholder(@NonNull View itemView) {
            super(itemView);
            txtfeedusername=itemView.findViewById(R.id.txtfeedusername);
            txtfeeddate=itemView.findViewById(R.id.txtfeeddate);
            txtfeeddesc=itemView.findViewById(R.id.txtfeeddesc);
            feedprofilepic=itemView.findViewById(R.id.txtfeedprofilepic);
            feedratingbar=itemView.findViewById(R.id.txtfeedrating);
        }
    }
}
