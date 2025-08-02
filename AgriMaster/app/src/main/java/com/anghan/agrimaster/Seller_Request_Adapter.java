package com.anghan.agrimaster;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Seller_Request_Adapter extends RecyclerView.Adapter<Seller_Request_Adapter.sellerrequestviewholder> {
    ArrayList<Model_registerseller> modelRegistersellerArrayList;
    Context context;
    String useof;

    public Seller_Request_Adapter(ArrayList<Model_registerseller> modelRegistersellerArrayList, Context context, String useof) {
        this.modelRegistersellerArrayList = modelRegistersellerArrayList;
        this.context = context;
        this.useof = useof;
    }

    @NonNull
    @Override
    public sellerrequestviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.sample_seller_request_card,parent,false);
        return new sellerrequestviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull sellerrequestviewholder holder, int position) {
        Model_registerseller myregisterseller=modelRegistersellerArrayList.get(position);
            String strstorename=myregisterseller.getSellerstorename();
            String strsellername= myregisterseller.getSellername();;
            String strmobilenumber= myregisterseller.getSellermobilenumber();
            holder.txtstorename.setText(strstorename);
            holder.txtsellername.setText(strsellername);
            holder.txtmobilenumber.setText(strmobilenumber);
            holder.seller_req_card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (useof.equals("Manageseller")){
                        Intent intent=new Intent(context,Manage_sellerdetail.class);
                        intent.putExtra("parseseller_request_id",myregisterseller.getSeller_request_id().toString());
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(intent);
                    }
                    if (useof.equals("Sellerrequest")){
                        Intent intent=new Intent(context,seller_request_detaile.class);
                        intent.putExtra("parseseller_request_id",myregisterseller.getSeller_request_id().toString());
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(intent);
                    }

                }
            });
    }

    @Override
    public int getItemCount() {
        return modelRegistersellerArrayList.size();
    }

    class sellerrequestviewholder extends RecyclerView.ViewHolder{
        TextView txtstorename,txtsellername,txtmobilenumber;
        CardView seller_req_card;
        public sellerrequestviewholder(@NonNull View itemView) {
            super(itemView);
            txtstorename=itemView.findViewById(R.id.sellerreq_storename);
            txtsellername=itemView.findViewById(R.id.sellerreq_sellername);
            txtmobilenumber=itemView.findViewById(R.id.sellerreq_mobilenumber);
            seller_req_card=itemView.findViewById(R.id.seller_req_card);
        }
    }
}
