package com.anghan.agrimaster;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class User_Adapter extends RecyclerView.Adapter<User_Adapter.userviewholder> {
    ArrayList<Model_User> arruserlist;
    Context context;

    public User_Adapter(ArrayList<Model_User> arruserlist, Context context) {
        this.arruserlist = arruserlist;
        this.context = context;
    }

    public User_Adapter() {
    }

    @NonNull
    @Override
    public userviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.user_card_sample_layout,parent,false);
        return new userviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull userviewholder holder, int position) {
        Model_User myusermodel=arruserlist.get(position);
        try{
            holder.txtcardusername.setText(myusermodel.getStruname());
        }
        catch (Exception e){

        }
        try{
            holder.txtcardemailid.setText(myusermodel.getStrusername());
        }
        catch (Exception e){

        }
        try{
            holder.txtcardmobile.setText(myusermodel.getStrumobile());
        }
        catch (Exception e){

        }
        try {
            Picasso.get().load(myusermodel.getStruprofilepic().toString()).into(holder.userprofilepic);
        }
        catch (Exception e){

        }
        holder.user_main_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context,User_detail.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("struserid",myusermodel.getStruid());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arruserlist.size();
    }

    class userviewholder extends RecyclerView.ViewHolder{
        TextView txtcardusername,txtcardemailid,txtcardmobile;
        ImageView userprofilepic;
        CardView user_main_card;
        public userviewholder(@NonNull View itemView) {
            super(itemView);
            txtcardusername=itemView.findViewById(R.id.txtadminname);
            txtcardemailid=itemView.findViewById(R.id.txtemailid);
            txtcardmobile=itemView.findViewById(R.id.txtpassword);
            userprofilepic=itemView.findViewById(R.id.txtcardprofileimage);
            user_main_card=itemView.findViewById(R.id.user_main_card);
        }
    }
}
