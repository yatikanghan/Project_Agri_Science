package com.anghan.agriscience;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Cart_Adapter extends RecyclerView.Adapter<Cart_Adapter.cartview>{
    ArrayList<Model_Cart> arrmainprodlist;
    Context context;
    public Cart_Adapter() {
    }

    public Cart_Adapter(ArrayList<Model_Cart> arrmainprodlist, Context context) {
        this.arrmainprodlist = arrmainprodlist;
        this.context = context;
    }
    FirebaseDatabase database=FirebaseDatabase.getInstance();

    @NonNull
    @Override
    public cartview onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.product_sample_layout,parent,false);
        return new cartview(view);
    }

    @Override
    public void onBindViewHolder(@NonNull cartview holder, int position) {
        Model_Cart myproductmodel=arrmainprodlist.get(position);
        database.getReference().child("Products").child(myproductmodel.getProductid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_product myprod=snapshot.getValue(Model_product.class);
                holder.txtprodtitle.setText(myprod.getProductname());
                holder.txtprodbrand.setText(myprod.getBrandname());
                holder.txtprodmrp.setText(myprod.getProductmrp());
                holder.txtprodsellprice.setText("₹ "+myprod.getSellingprice());
                int discount=100-((Integer.parseInt(myprod.getSellingprice()) * 100)/ Integer.parseInt(myprod.getProductmrp()));
                holder.txtproddiscount.setText(String.valueOf(discount)+"% off");
                try {
                    Picasso.get().load(myprod.getProductimage()).into(holder.txtprodimage);
                }
                catch (Exception e){

                }
                holder.mainprodcard.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        Intent intent=new Intent(context,Product_detail.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        intent.putExtra("productclickid",myproductmodel.getProductid());
                        context.startActivity(intent);


                    }
                });
                FirebaseAuth mAuth=FirebaseAuth.getInstance();
                holder.removecart.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        database.getReference().child("Cartorder").child(mAuth.getUid()).child(myproductmodel.getCartid()).removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                Toast.makeText(context, "removed", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }

    @Override
    public int getItemCount() {
        return arrmainprodlist.size();
    }

    class cartview extends RecyclerView.ViewHolder{
        TextView txtprodtitle,txtprodbrand,txtprodmrp,txtprodsellprice,txtproddiscount,txtordeqty;
        ImageView txtprodimage,removecart;
        CardView mainprodcard;
        public cartview(@NonNull View itemView) {
            super(itemView);
            txtprodtitle=itemView.findViewById(R.id.txtprodtitle);
            txtprodbrand=itemView.findViewById(R.id.txtprodbrand);
            txtprodmrp=itemView.findViewById(R.id.txtprodmrp);
            txtprodsellprice=itemView.findViewById(R.id.txtprodsellingprice);
            txtproddiscount=itemView.findViewById(R.id.txtproddiscount);
            txtprodimage=itemView.findViewById(R.id.txtprodimage);
            mainprodcard=itemView.findViewById(R.id.txtprodcard);
            txtordeqty=itemView.findViewById(R.id.txtorderqty);
            removecart=itemView.findViewById(R.id.removecart);

        }
    }
}
