package com.anghan.agrimaster;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.orderviewholder> {
    Context context;
    ArrayList<Model_Order> arrlstorder;

    public OrderAdapter(Context context, ArrayList<Model_Order> arrlstorder) {
        this.context = context;
        this.arrlstorder = arrlstorder;
    }

    FirebaseDatabase database=FirebaseDatabase.getInstance();
    @NonNull
    @Override
    public orderviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.order_layout,parent,false);
        return new orderviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull orderviewholder holder, int position) {
        Model_Order myorder=arrlstorder.get(position);
        database.getReference().child("Products").child(myorder.getProductid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_Product myproduct=snapshot.getValue(Model_Product.class);
                try{
                    Picasso.get().load(myproduct.getProductimage()).into(holder.prodimg);
                }
                catch (Exception e){}
                try{
                        holder.txtprodname.setText(myproduct.getProductname().toString());
                }
                catch (Exception e){}
                try{
                        holder.txtprodbrand.setText(myproduct.getBrandname().toString());
                }
                catch (Exception e){}
                try{
                        holder.txtorderqty.setText(myorder.getOrderqty().toString());
                }
                catch (Exception e){}
                try{
                        holder.txttotalprice.setText(" ₹ "+myorder.getOrderamount().toString());
                }
                catch (Exception e){}
                try{
                        holder.txtorderstatus.setText(myorder.getStatus().toString());
                }
                catch (Exception e){}
                try{
                        holder.txtorderdate.setText(myorder.getDate().toString());
                }
                catch (Exception e){}
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        holder.ordercard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context,orderdetails.class);
                intent.putExtra("clickorderid",myorder.getOrderid());
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrlstorder.size();
    }

    class orderviewholder extends RecyclerView.ViewHolder{
        CardView ordercard;
        ImageView prodimg;
        TextView txtprodname,txtprodbrand,txtorderqty,txttotalprice,txtorderstatus,txtorderdate;
        public orderviewholder(@NonNull View itemView) {
            super(itemView);
            ordercard=itemView.findViewById(R.id.ordercardview);
            prodimg=itemView.findViewById(R.id.prodimg);
            txtprodname=itemView.findViewById(R.id.strprodtitle);
            txtprodbrand=itemView.findViewById(R.id.strprodbrand);
            txtorderqty=itemView.findViewById(R.id.strorderqty);
            txttotalprice=itemView.findViewById(R.id.strtotalprice);
            txtorderstatus=itemView.findViewById(R.id.strorderstatus);
            txtorderdate=itemView.findViewById(R.id.strorderdate);
        }
    }
}
