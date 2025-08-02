package com.anghan.agrimaster;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class Comment_Adapter extends RecyclerView.Adapter<Comment_Adapter.commentviewholder> {
    ArrayList<Comment_model> commentModelsarr;
    Context context;

    public Comment_Adapter(ArrayList<Comment_model> commentModelsarr, Context context) {
        this.commentModelsarr = commentModelsarr;
        this.context = context;
    }

    public Comment_Adapter() {
    }

    @NonNull
    @Override
    public commentviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.comment_sample_layout,parent,false);
        return new commentviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull commentviewholder holder, int position) {
        Comment_model mycomment_model=commentModelsarr.get(position);
        holder.txtemail.setText(mycomment_model.getEmailid());
        holder.txtdate.setText(mycomment_model.getCommentdate());
        holder.txtdesc.setText(mycomment_model.getCommenttext());
    }

    @Override
    public int getItemCount() {
        return commentModelsarr.size();
    }

    class commentviewholder extends RecyclerView.ViewHolder{
        RoundedImageView comment_profilepic;
        TextView txtemail,txtdate,txtdesc;
        public commentviewholder(@NonNull View itemView) {
            super(itemView);
            comment_profilepic=itemView.findViewById(R.id.comment_pro_pic);
            txtemail=itemView.findViewById(R.id.comment_emailid);
            txtdate=itemView.findViewById(R.id.comment_date);
            txtdesc=itemView.findViewById(R.id.comment_desc);
        }
    }
}

