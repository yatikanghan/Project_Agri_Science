package com.anghan.agriscience;


import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.makeramen.roundedimageview.RoundedImageView;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class post_Adapter extends RecyclerView.Adapter<post_Adapter.postviewholder> {
     ArrayList<Model_post> model_post;
     Context context;
     Activity myactivity;
     boolean pliked=false;
     boolean psaved=false;


     FirebaseAuth mAuth=FirebaseAuth.getInstance();
     FirebaseDatabase database=FirebaseDatabase.getInstance();


    public post_Adapter(ArrayList<Model_post> model_post, Context context) {
        this.model_post = model_post;
        this.context = context;
    }

    public post_Adapter(ArrayList<Model_post> model_post, Context context, Activity myactivity) {
        this.model_post = model_post;
        this.context = context;
        this.myactivity = myactivity;
    }

    public post_Adapter() {
    }

    @NonNull
    @Override
    public postviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.model_sample_news,parent,false);
        return new postviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull postviewholder holder, int position) {

        Model_post mymodelpost=model_post.get(position);

            try{
                holder.posttitle.setText(mymodelpost.getPosttitle());
                Picasso.get().load(mymodelpost.getPostimgurl()).into(holder.postimageview);
                holder.postdate.setText(mymodelpost.getPostdate());
                holder.postsource.setText(mymodelpost.getPostsource());

            }
            catch (Exception e){

            }


//       --------------------------------------------- post click to detail ---------------------------------------------------
            try {
                holder.mainview.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent=new Intent(context,post_detail.class);
                        intent.putExtra("clickpostid",mymodelpost.getPostid());
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(intent);
                    }
                });
            }
            catch (Exception e){

            }
//        --------------------------------------------- post share  -------------------------------------------------------
        holder.postshare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent  intent = new Intent();
                intent.setAction(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT,  mymodelpost.getPosttitle()+"\n"+ mymodelpost.getPostsource()+"\n\nDescription :\n"+mymodelpost.getPostdesc()+"\n\n"+"INSTALL AGRISCIENCE APPLICATION FOR MORE KNOWLEDGE...");
                try{
                    myactivity.startActivity(Intent.createChooser(intent, "Share via"));
                }
                catch (Exception e){

                }
            }
        });


//        --------------------------------------------- post like check -------------------------------------------------------

                try {
                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postlike").child(mAuth.getUid()).addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.exists()){
                                holder.postlikeicon.setImageResource(R.drawable.like_icon);
                            }
                            else {
                                holder.postlikeicon.setImageResource(R.drawable.unlike_icon);
                            }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                catch (Exception e){

                }


//        --------------------------------------------- post like btn -------------------------------------------------------

                holder.postlike.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (mAuth.getCurrentUser()!=null){
                            try {
                                if (pliked == false) {
                                    holder.postlikeicon.setImageResource(R.drawable.like_icon);
                                    Like_model like_model = new Like_model(mAuth.getUid().toString());
                                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postlike").child(mAuth.getUid().toString()).setValue(like_model).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()) {

                                            } else {
                                                Toast.makeText(context, "something wrong", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                                    pliked = true;
                                } else {
                                    holder.postlikeicon.setImageResource(R.drawable.unlike_icon);
                                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postlike").child(mAuth.getUid().toString()).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {

                                        }
                                    });
                                    pliked = false;
                                }
                            }
                            catch (Exception e){}
                        }
                        else {
                            singinrequire();
                        }
                    }
                });




//        --------------------------------------------- post save check -------------------------------------------------------
            try {
                database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postsave").child(mAuth.getUid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()){
                            holder.postsaveicon.setImageResource(R.drawable.save_icon);
                            pliked=true;
                        }
                        else {
                            holder.postsaveicon.setImageResource(R.drawable.un_save_icon);
                            psaved=false;
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }
            catch (Exception e){

            }


//        --------------------------------------------- post save  -------------------------------------------------------
            holder.postsaved.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (mAuth.getCurrentUser()!=null){
                            try{
                                if (psaved==false){
                                    holder.postsaveicon.setImageResource(R.drawable.save_icon);
                                    save_model save_model=new save_model(mAuth.getUid().toString());
                                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postsave").child(mAuth.getUid().toString()).setValue(save_model).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()){

                                            }
                                            else {
                                                Toast.makeText(context, "something wrong", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                                    psaved=true;
                                }
                                else {
                                    holder.postsaveicon.setImageResource(R.drawable.un_save_icon);
                                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("postsave").child(mAuth.getUid().toString()).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {

                                        }
                                    });
                                    psaved=false;
                                }
                            }
                            catch (Exception e){

                            }
                        }
                        else {
                            singinrequire();
                        }
                    }
                });

//    ------------------------------------------------ comment -------------------------------------------------
        holder.postcomment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                BottomSheetDialog dialog = new BottomSheetDialog(context);
//                dialog.setContentView(R.layout.activity_testactivity);
//                dialog.show();
                    final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(myactivity);
                    bottomSheetDialog.setContentView(R.layout.fragment_main_post_comment_bottomsheet_dialog);
                    EditText txtcommenttext=bottomSheetDialog.findViewById(R.id.txtcommenttext);
                    ImageView btnsendcomment=bottomSheetDialog.findViewById(R.id.btnssendcomment);
                    RecyclerView comment_recycler=bottomSheetDialog.findViewById(R.id.commentrecyclerview);
                    ArrayList<Comment_model> commentModels=new ArrayList<>();
                    Comment_Adapter adapter=new Comment_Adapter(commentModels,context);
                    comment_recycler.setLayoutManager(new LinearLayoutManager(context));
                    comment_recycler.setAdapter(adapter);

                    try{
                        bottomSheetDialog.show();
                    }catch(Exception e){

                    }
                    Date mDate=new Date();

                    btnsendcomment.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (mAuth.getCurrentUser()!=null){
                                String strcommenttext=txtcommenttext.getText().toString();
                                String strcommentid=String.valueOf(mDate.getTime());
                                String strcommentdate= new SimpleDateFormat("dd-MM-yyyy").format(new Date());

                                if (!strcommenttext.equals("")){
                                    Comment_model addcommentmodel=new Comment_model("comment"+strcommentid,mAuth.getCurrentUser().getEmail().toString(),strcommenttext,strcommentdate);
                                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("Postcomment").child(strcommentid).setValue(addcommentmodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()){
                                                Toast.makeText(context, "success", Toast.LENGTH_SHORT).show();
                                            }
                                            else {

                                            }
                                        }
                                    });
                                }
                            }
                            else {
                                singinrequire();
                            }
                        }
                    });
                    database.getReference().child("Posts").child(mymodelpost.getPostid()).child("Postcomment").addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.exists()){
                                commentModels.clear();


                                for (DataSnapshot dataSnapshot: snapshot.getChildren()){
                                    try{
                                        Comment_model showcommentmodel=dataSnapshot.getValue(Comment_model.class);
                                        commentModels.add(showcommentmodel);
                                    }
                                    catch (Exception e){
                                        Log.d("ddddd",e.toString());
                                    }
                                }
                                adapter.notifyDataSetChanged();
                            }
                            else{

                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });

            }
        });


    }

    private void singinrequire() {
        Intent intent=new Intent(context,signin.class);
        context.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return model_post.size();
    }

    class postviewholder extends RecyclerView.ViewHolder{
        RoundedImageView postimageview;
        ImageView postlikeicon,postcommenticon,postshareicon,postsaveicon;
        TextView posttitle,postsource,postdate;
        LinearLayout postlike,postshare,postcomment,postsaved,mainview;
        public postviewholder(@NonNull View itemView) {
            super(itemView);
            postimageview=itemView.findViewById(R.id.postimage);
            posttitle=itemView.findViewById(R.id.posttitle);
            postsource=itemView.findViewById(R.id.postsource);
            postdate=itemView.findViewById(R.id.postdate);
            postlike=itemView.findViewById(R.id.postlikebtn);
            postcomment=itemView.findViewById(R.id.postcommentbtn);
            postshare=itemView.findViewById(R.id.postsharebtn);
            postsaved=itemView.findViewById(R.id.postsavebtn);
            postlikeicon=itemView.findViewById(R.id.postlikeicon);
            postcommenticon=itemView.findViewById(R.id.postcommenticon);
            postshareicon=itemView.findViewById(R.id.postshareicon);
            postsaveicon=itemView.findViewById(R.id.postsaveicon);
            mainview=itemView.findViewById(R.id.Main_card_post_frame);
        }
    }
}
