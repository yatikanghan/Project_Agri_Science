package com.anghan.agrimaster;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Date;

public class post_detail extends AppCompatActivity {
    boolean pliked;
    boolean psaved=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_detail);
        Intent intent=getIntent();
        String strpostid= intent.getStringExtra("clickpostid");

        FirebaseDatabase database=FirebaseDatabase.getInstance();


        LinearLayout postlike,postshare,postcomment,postsaved,mainview;
        ImageView postlikeicon,postcommenticon,postshareicon,postsaveicon;
        postlike=findViewById(R.id.postlikebtn);
        postcomment=findViewById(R.id.postcommentbtn);
        postshare=findViewById(R.id.postsharebtn);
        postsaved=findViewById(R.id.postsavebtn);
        postlikeicon=findViewById(R.id.postlikeicon);
        postcommenticon=findViewById(R.id.postcommenticon);
        postshareicon=findViewById(R.id.postshareicon);
        postsaveicon=findViewById(R.id.postsaveicon);
        TextView countlike =findViewById(R.id.countlike);
        pliked=false;


//        ---------------- count like ----------------------------
        database.getReference().child("Posts").child(strpostid).child("postlike").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for(DataSnapshot dataSnapshot:snapshot.getChildren()){

                }
                countlike.setText(String.valueOf(snapshot.getChildrenCount()));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

//        --------------------- like -----------------------
        database.getReference().child("Posts").child(strpostid).child("postlike").child("ADMIN").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    postlikeicon.setImageResource(R.drawable.like_icon);
                }
                else {
                    postlikeicon.setImageResource(R.drawable.unlike_icon);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        postlike.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (pliked==false){
                    postlikeicon.setImageResource(R.drawable.like_icon);
                    Like_model like_model=new Like_model("ADMIN".toString());
                    database.getReference().child("Posts").child(strpostid).child("postlike").child("ADMIN".toString()).setValue(like_model).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){

                            }
                            else {
                                Toast.makeText(post_detail.this, "something wrong", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                    pliked=true;
                }
                else {
                    postlikeicon.setImageResource(R.drawable.unlike_icon);
                    database.getReference().child("Posts").child(strpostid).child("postlike").child("ADMIN".toString()).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {

                        }
                    });
                    pliked=false;
                }
            }
        });
        Switch sw = (Switch) findViewById(R.id.btnactivedeactive);
        database.getReference().child("Posts").child(strpostid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Model_post mypost=snapshot.getValue(Model_post.class);
                if (mypost.getPoststatus().equals("Active")){
                    sw.setChecked(true);
                }
                else {
                    sw.setChecked(false);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {

                    database.getReference().child("Posts").child(strpostid).child("poststatus").setValue("Active").addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            Toast.makeText(post_detail.this, "Active Post", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {

                    database.getReference().child("Posts").child(strpostid).child("poststatus").setValue("Deactive").addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            Toast.makeText(post_detail.this, "Deactive Post", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });

//        ---------------------------------- fill data ----------------------------------
        TextView txttitle,txtpostdiscription;
        ImageView viewpostimage;
        txttitle=findViewById(R.id.txtposttitle);
        viewpostimage=findViewById(R.id.viewpostimage);
        txtpostdiscription=findViewById(R.id.txtpostdesc);

        database.getReference().child("Posts").child(strpostid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                Model_post detailpostmodel=snapshot.getValue(Model_post.class);
                txttitle.setText(detailpostmodel.getPosttitle().toString());
                txtpostdiscription.setText(detailpostmodel.getPostdesc());
                Picasso.get().load(detailpostmodel.getPostimgurl().toString()).into(viewpostimage);

                postshare.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent  intent = new Intent();
                        intent.setAction(Intent.ACTION_SEND);
                        intent.setType("text/plain");
                        intent.putExtra(Intent.EXTRA_TEXT,  detailpostmodel.getPosttitle()+"\n"+ detailpostmodel.getPostsource()+"\n\nDescription :\n"+detailpostmodel.getPostdesc()+"\n\n"+"INSTALL AGRISCIENCE APPLICATION FOR MORE KNOWLEDGE...");
                        startActivity(Intent.createChooser(intent, "Share via"));
                    }
                });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(post_detail.this, "err", Toast.LENGTH_SHORT).show();
            }
        });


//        ---------------------------------- comment  ----------------------------------
        postcomment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                BottomSheetDialog dialog = new BottomSheetDialog(context);
//                dialog.setContentView(R.layout.activity_testactivity);
//                dialog.show();
                final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(post_detail.this);
                bottomSheetDialog.setContentView(R.layout.fragment_main_post_comment_bottomsheet_dialog);
                EditText txtcommenttext=bottomSheetDialog.findViewById(R.id.txtcommenttext);
                ImageView btnsendcomment=bottomSheetDialog.findViewById(R.id.btnssendcomment);
                RecyclerView comment_recycler=bottomSheetDialog.findViewById(R.id.commentrecyclerview);
                ArrayList<Comment_model> commentModels=new ArrayList<>();
                Comment_Adapter adapter=new Comment_Adapter(commentModels,post_detail.this);
                comment_recycler.setLayoutManager(new LinearLayoutManager(post_detail.this));
                comment_recycler.setAdapter(adapter);

                bottomSheetDialog.show();
                Date mDate=new Date();

                btnsendcomment.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String strcommenttext=txtcommenttext.getText().toString();
                        String strcommentid=String.valueOf(mDate.getTime());
                        String strcommentdate=String.valueOf(mDate.getTime());
                        if (!strcommenttext.equals("")){
                            Comment_model addcommentmodel=new Comment_model("comment"+strcommentid,"ADMIN",strcommenttext,strcommentdate);
                            database.getReference().child("Posts").child(strpostid).child("Postcomment").child(strcommentid).setValue(addcommentmodel).addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()){
                                        Toast.makeText(post_detail.this, "success", Toast.LENGTH_SHORT).show();
                                    }
                                    else {

                                    }
                                }
                            });
                        }
                    }
                });
                database.getReference().child("Posts").child(strpostid).child("Postcomment").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()){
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

//        ------------------------------------------------ save post -------------------------------------------------------
        try {
            database.getReference().child("Posts").child(strpostid).child("postsave").child("ADMIN").addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()){
                        postsaveicon.setImageResource(R.drawable.save_icon);
                        psaved=true;
                    }
                    else {
                        postsaveicon.setImageResource(R.drawable.un_save_icon);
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
        postsaved.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               try{
                        if (psaved==false){
                            postsaveicon.setImageResource(R.drawable.save_icon);
                            save_model save_model=new save_model("ADMIN");
                            database.getReference().child("Posts").child(strpostid).child("postsave").child("ADMIN").setValue(save_model).addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()){

                                    }
                                    else {
                                        Toast.makeText(post_detail.this, "something wrong", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                            psaved=true;
                        }
                        else {
                            postsaveicon.setImageResource(R.drawable.un_save_icon);
                            database.getReference().child("Posts").child(strpostid).child("postsave").child("ADMIN").removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {

                                }
                            });
                            psaved=false;
                        }
                    }
                    catch (Exception e){}
                }

            }
        );


    }
}