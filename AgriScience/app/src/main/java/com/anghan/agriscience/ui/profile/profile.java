package com.anghan.agriscience.ui.profile;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.anghan.agriscience.Manage_profile_profile;
import com.anghan.agriscience.Model_User;
import com.anghan.agriscience.R;
import com.anghan.agriscience.about_us;
import com.anghan.agriscience.client_feedback;
import com.anghan.agriscience.contact_us;
import com.anghan.agriscience.save_post;
import com.anghan.agriscience.signin;
import com.anghan.agriscience.yourorder;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

public class profile extends Fragment {

    public profile() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_profile, container, false);


        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        TextView txtusername=view.findViewById(R.id.profile_username);
        TextView txtmobile=view.findViewById(R.id.txtmobilenumber);
        ImageView edit_profile_image=view.findViewById(R.id.edit_profile_image);

        CardView card_profile_feedback=view.findViewById(R.id.profile_feedback);
        CardView profile_editprofile=view.findViewById(R.id.profile_editprofile);
        CardView profile_savepost=view.findViewById(R.id.profile_savepost);
        CardView profile_logout=view.findViewById(R.id.profile_logout);
        CardView profile_aboutus=view.findViewById(R.id.profile_aboutus);
        CardView profile_contactus=view.findViewById(R.id.profile_contactus);
        CardView profile_yourorder=view.findViewById(R.id.profile_yourorder);
        CardView profile_signin=view.findViewById(R.id.profile_signin);

        if (mAuth.getCurrentUser()==null){
            card_profile_feedback.setVisibility(View.GONE);
            profile_editprofile.setVisibility(View.GONE);
            profile_logout.setVisibility(View.GONE);
            profile_yourorder.setVisibility(View.GONE);
            profile_savepost.setVisibility(View.GONE);

            profile_signin.setVisibility(View.VISIBLE);
        }
        else {
            profile_signin.setVisibility(View.GONE);
        }


        card_profile_feedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), client_feedback.class);
                startActivity(intent);
            }
        });
        profile_signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),signin.class);
                startActivity(intent);
            }
        });

        profile_editprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), Manage_profile_profile.class);
                startActivity(intent);
            }
        });



        if (mAuth.getCurrentUser()!=null) {
            database.getReference().child("Users").child(mAuth.getUid().toString()).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    Model_User myuser = snapshot.getValue(Model_User.class);

                    txtusername.setText(myuser.getStruname());
                    txtmobile.setText(myuser.getStrumobile());
                    try {

                        Picasso.get().load(myuser.getStruprofilepic()).into(edit_profile_image);
                    } catch (Exception e) {

                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
        }else{
            txtusername.setText("Sign in require");
            txtmobile.setText("");
        }


        profile_savepost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), save_post.class);
                getContext().startActivity(intent);
            }
        });

        profile_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(getContext());
                builder.setTitle("Logout");
                builder.setMessage("Are you sure?");
                builder.setCancelable(true);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Intent intent=new Intent(getContext(), signin.class);
                        getContext().startActivity(intent);
                        mAuth.signOut();
                        getActivity().finish();
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog alertDialog= builder.create();
                alertDialog.show();
            }
        });

        profile_aboutus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), about_us.class);
                getContext().startActivity(intent);
            }
        });

        profile_contactus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), contact_us.class);
                getContext().startActivity(intent);
            }
        });


        profile_yourorder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), yourorder.class);
                getContext().startActivity(intent);
            }
        });



        return view;
    }
}