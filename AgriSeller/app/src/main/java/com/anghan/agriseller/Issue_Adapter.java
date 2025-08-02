package com.anghan.agriseller;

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

public class Issue_Adapter extends RecyclerView.Adapter<Issue_Adapter.issueviewholder> {
    ArrayList<Model_sellersupport> arrsupportlist;
    Context context;

    public Issue_Adapter(ArrayList<Model_sellersupport> arrsupportlist, Context context) {
        this.arrsupportlist = arrsupportlist;
        this.context = context;
    }

    public Issue_Adapter() {
    }

    @NonNull
    @Override
    public issueviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.seller_issue_sample_card,parent,false);
        return new issueviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull issueviewholder holder, int position) {
        Model_sellersupport mysupportmodel=arrsupportlist.get(position);
        holder.txtissuetitle.setText(mysupportmodel.getIssue_title());
        holder.txtissuedate.setText(mysupportmodel.getReportdate());
        holder.txtissuestatus.setText(mysupportmodel.getIssue_status());
        holder.txtissuetype.setText(mysupportmodel.getIssue_type());
        holder.issuecard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context,seller_issue_detail.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("strissueid",mysupportmodel.getIssue_id());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrsupportlist.size();
    }

    class issueviewholder extends RecyclerView.ViewHolder{
        TextView txtissuetitle,txtissuedate,txtissuestatus,txtissuetype;
        CardView issuecard;
        public issueviewholder(@NonNull View itemView) {
            super(itemView);
            txtissuetitle=itemView.findViewById(R.id.txtviewissuetitle);
            txtissuedate=itemView.findViewById(R.id.txtviewissuedate);
            txtissuestatus=itemView.findViewById(R.id.txtviewissuestatus);
            txtissuetype=itemView.findViewById(R.id.txtviewissuetype);
            issuecard=itemView.findViewById(R.id.issuecard);
        }
    }
}
