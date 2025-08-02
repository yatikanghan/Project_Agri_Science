package com.anghan.agrimaster;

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

import java.util.ArrayList;

public class Feedback_Adapter extends RecyclerView.Adapter<Feedback_Adapter.feedviewholder>  {
    ArrayList<Model_Feedback> arrfeedmodellist;
    Context context;
    String activity;
    Activity myactivity;

    public Feedback_Adapter(ArrayList<Model_Feedback> arrfeedmodellist, Context context, String activity, Activity myactivity) {
        this.arrfeedmodellist = arrfeedmodellist;
        this.context = context;
        this.activity=activity;
    }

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

        if (activity=="clients") {
            database.getReference().child("Users").child(myfeedback.getStruserid()).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    Model_User myseller = snapshot.getValue(Model_User.class);
                    holder.txtfeedusername.setText(myseller.getStruname());
                    holder.txtfeeddate.setText(myfeedback.getStrfeeddate());
                    holder.txtfeeddesc.setText(myfeedback.getStrreview());
                    holder.feedratingbar.setRating(Float.parseFloat(myfeedback.getStrratingstar()));

                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
        }
        else if(activity=="sellers"){
            database.getReference().child("Sellers").child(myfeedback.getStruserid()).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    Model_registerseller myseller = snapshot.getValue(Model_registerseller.class);
                    holder.txtfeedusername.setText(myseller.getSellerstorename());
                    holder.txtfeeddate.setText(myfeedback.getStrfeeddate());
                    holder.txtfeeddesc.setText(myfeedback.getStrreview());
                    holder.feedratingbar.setRating(Float.parseFloat(myfeedback.getStrratingstar()));

                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
            }
//        AlertDialog.Builder builder=new AlertDialog.Builder(context);
        holder.btndeletefeed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                builder.setTitle("Delete Feedback");
//                builder.setMessage("Are you sure?");
//                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (activity=="sellers"){
                            database.getReference().child("Seller_Feedback").child(myfeedback.getStruserid()).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()){
                                        Toast.makeText(context, "Feedback Removed", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                        }
                        else {
                            database.getReference().child("Client_Feedback").child(myfeedback.getStruserid()).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()){
                                        Toast.makeText(context, "Feedback Removed", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                        }
//                    }
//                });
//                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialogInterface, int i) {
//                        dialogInterface.dismiss();
//                    }
//                });
//                AlertDialog alertdeletefeed= builder.create();
//                alertdeletefeed.show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrfeedmodellist.size();
    }

    class feedviewholder extends RecyclerView.ViewHolder{
        TextView txtfeedusername,txtfeeddate,txtfeeddesc;
        ImageView feedprofilepic,btndeletefeed;
        RatingBar feedratingbar;
        public feedviewholder(@NonNull View itemView) {
            super(itemView);
            txtfeedusername=itemView.findViewById(R.id.txtfeedusername);
            txtfeeddate=itemView.findViewById(R.id.txtfeeddate);
            txtfeeddesc=itemView.findViewById(R.id.txtfeeddesc);
            feedprofilepic=itemView.findViewById(R.id.txtfeedprofilepic);
            btndeletefeed=itemView.findViewById(R.id.btndeletefeed);
            feedratingbar=itemView.findViewById(R.id.txtfeedrating);
        }
    }
}
