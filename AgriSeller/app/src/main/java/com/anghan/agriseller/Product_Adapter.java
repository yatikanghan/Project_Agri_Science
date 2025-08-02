package com.anghan.agriseller;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Product_Adapter extends RecyclerView.Adapter<Product_Adapter.prodviewholder> {
    ArrayList<Model_Product> arrmainprodlist;
    Context context;
    String struseof;

    public Product_Adapter(ArrayList<Model_Product> arrmainprodlist, Context context, String struseof) {
        this.arrmainprodlist = arrmainprodlist;
        this.context = context;
        this.struseof = struseof;
    }

    @NonNull
    @Override
    public prodviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.product_sample_layout,parent,false);
        return new prodviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull prodviewholder holder, int position) {
        Model_Product myproductmodel=arrmainprodlist.get(position);
        holder.txtprodtitle.setText(myproductmodel.getProductname());
        holder.txtprodbrand.setText(myproductmodel.getBrandname());
        holder.txtprodmrp.setText(myproductmodel.getProductmrp());
        holder.txtprodsellprice.setText("₹ "+myproductmodel.getSellingprice());
        int discount=100-((Integer.parseInt(myproductmodel.getSellingprice()) * 100)/ Integer.parseInt(myproductmodel.getProductmrp()));
        holder.txtproddiscount.setText(String.valueOf(discount)+"% off");
        holder.txtprodrating.setRating(0);
        try {
            Picasso.get().load(myproductmodel.getProductimage()).into(holder.txtprodimage);
        }
        catch (Exception e){

        }

        holder.mainprodcard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (struseof.equals("ApprovalProduct")){
                    Intent intent=new Intent(context,Pendingproduct_detail.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("productclickid",myproductmodel.getProductid());
                    context.startActivity(intent);
                }
                if (struseof.equals("ManageProduct")){
                    Intent intent=new Intent(context,Product_detail.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("productclickid",myproductmodel.getProductid());
                    context.startActivity(intent);
                }
                if (struseof.equals("DeactiveProduct")){
                    Intent intent=new Intent(context,Product_detail.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("productclickid",myproductmodel.getProductid());
                    context.startActivity(intent);
                }


            }
        });

    }

    @Override
    public int getItemCount() {
        return arrmainprodlist.size();
    }

    class prodviewholder extends RecyclerView.ViewHolder {
        TextView txtprodtitle,txtprodbrand,txtprodmrp,txtprodsellprice,txtproddiscount;
        ImageView txtprodimage;
        RatingBar txtprodrating;
        CardView mainprodcard;
        public prodviewholder(@NonNull View itemView) {
            super(itemView);
            txtprodtitle=itemView.findViewById(R.id.txtprodtitle);
            txtprodbrand=itemView.findViewById(R.id.txtprodbrand);
            txtprodmrp=itemView.findViewById(R.id.txtprodmrp);
            txtprodsellprice=itemView.findViewById(R.id.txtprodsellingprice);
            txtproddiscount=itemView.findViewById(R.id.txtproddiscount);
            txtprodimage=itemView.findViewById(R.id.txtprodimage);
            txtprodrating=itemView.findViewById(R.id.txtprodrating);
            mainprodcard=itemView.findViewById(R.id.txtprodcard);
        }
    }
}
