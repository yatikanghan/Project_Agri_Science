package com.anghan.agriscience;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.ArrayList;

public class Main_post_comment_bottomsheet_dialog extends BottomSheetDialogFragment {


    public Main_post_comment_bottomsheet_dialog() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_main_post_comment_bottomsheet_dialog, container, false);

        
//        ArrayList<Comment_model> commentModels=new ArrayList<>();
//        commentModels.add(new Comment_model("01","yatikanghan883@gmail.com","this is an interesting post","26-nov 2022"));
//        commentModels.add(new Comment_model("02","omanghan883@gmail.com","interesting post","26-nov 2022"));
//        commentModels.add(new Comment_model("01","yatikanghan883@gmail.com","this is an interesting post","26-nov 2022"));
//        commentModels.add(new Comment_model("02","omanghan883@gmail.com","interesting post","26-nov 2022"));
//        RecyclerView comment_recycler=view.findViewById(R.id.commentrecyclerview);
//        Comment_Adapter adapter=new Comment_Adapter(commentModels,getContext());
//        comment_recycler.setLayoutManager(new LinearLayoutManager(getContext()));
//        comment_recycler.setAdapter(adapter);
        return view;
    }
}