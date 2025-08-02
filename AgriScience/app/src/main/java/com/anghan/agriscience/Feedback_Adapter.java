package com.anghan.agriscience;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Feedback_Adapter extends RecyclerView.Adapter<Feedback_Adapter.feedviewholder>  {
    ArrayList<feedback_model> arrfeedmodellist;
    Context context;


    public Feedback_Adapter(ArrayList<feedback_model> arrfeedmodellist, Context context) {
        this.arrfeedmodellist = arrfeedmodellist;
        this.context = context;
    }

    public Feedback_Adapter() {
    }

    @NonNull
    @Override
    public feedviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.orderfeedlayout,parent,false);
        return new feedviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull feedviewholder holder, int position) {
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        feedback_model myfeedback=arrfeedmodellist.get(position);

            database.getReference().child("Users").child(myfeedback.getUserid()).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    Model_User myseller = snapshot.getValue(Model_User.class);
                    holder.txtfeedusername.setText(myseller.getStruname());
                    holder.txtfeeddate.setText(myfeedback.getReviewdate());
                    holder.txtfeeddesc.setText(myfeedback.getDesc());
                    holder.feedratingbar.setRating(Float.parseFloat(myfeedback.getRatting()));
                    Picasso.get().load(myseller.getStruprofilepic()).into(holder.feedprofilepic);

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
