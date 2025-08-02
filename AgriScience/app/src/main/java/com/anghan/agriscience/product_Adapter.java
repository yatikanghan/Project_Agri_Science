package com.anghan.agriscience;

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

public class product_Adapter extends RecyclerView.Adapter<product_Adapter.productviewholder> {

    ArrayList<Model_product> mainproductlist;
    Context context;

    public product_Adapter(ArrayList<Model_product> mainproductlist, Context context) {
        this.mainproductlist = mainproductlist;
        this.context = context;
    }

    @NonNull
    @Override
    public productviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.product_sample_card,parent,false);
        return new productviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull productviewholder holder, int position) {
        Model_product myproductmodel=mainproductlist.get(position);
        holder.producttitletxt.setText(myproductmodel.getProductname());
        holder.productmrptxt.setText(" ₹ "+myproductmodel.getProductmrp());
        holder.productsellingpricetxt.setText(" ₹ "+myproductmodel.getSellingprice());
        int discount=100-((Integer.parseInt(myproductmodel.getSellingprice()) * 100)/ Integer.parseInt(myproductmodel.getProductmrp()));
        holder.productdiscounttxt.setText(String.valueOf(discount)+"% off");
        try{
            holder.productrating.setRating(Float.parseFloat(myproductmodel.feedback.getRatting().toString()));
        }
        catch (Exception e){}
        try {
            Picasso.get().load(myproductmodel.getProductimage()).into(holder.productimage);
        }catch (Exception e){

        }

        holder.cardonclick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context,Product_detail.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("productclickid",myproductmodel.getProductid());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mainproductlist.size();
    }

    class productviewholder extends RecyclerView.ViewHolder{
        ImageView productimage;
        TextView producttitletxt,productmrptxt,productsellingpricetxt,productdiscounttxt;
        RatingBar productrating;
        CardView cardonclick;
        public productviewholder(@NonNull View itemView) {
            super(itemView);
            productimage=itemView.findViewById(R.id.product_image);
            producttitletxt=itemView.findViewById(R.id.producttitletxt);
            productmrptxt=itemView.findViewById(R.id.productmrptxt);
            productsellingpricetxt=itemView.findViewById(R.id.productsellingpricetxt);
            productdiscounttxt=itemView.findViewById(R.id.productdiscounttxt);
            productrating=itemView.findViewById(R.id.productavgrating);
            cardonclick=itemView.findViewById(R.id.cardonclick);
        }
    }
}
