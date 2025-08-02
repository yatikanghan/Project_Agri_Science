package com.anghan.agriscience.ui.home;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.anghan.agriscience.Model_post;
import com.anghan.agriscience.R;
import com.anghan.agriscience.post_Adapter;
import com.anghan.agriscience.weather_bottomsheet_dialog;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.json.JSONObject;

import java.util.ArrayList;

public class home extends Fragment {


    public home() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_home, container, false);

//        ---------------------------------------------- post shimmer view ---------------------------------

        ShimmerFrameLayout shimmerFrameLayout=view.findViewById(R.id.shimmerlayout);
        shimmerFrameLayout.startShimmer();






//        ---------------------------------------------- post recycler view ---------------------------------


        SharedPreferences sharedPreferences=getActivity().getSharedPreferences("agriscience", Context.MODE_PRIVATE);
        String currentcity=sharedPreferences.getString("agriscience_weathercity","india");
//        Toast.makeText(view.getContext(), currentcity, Toast.LENGTH_SHORT).show();
        CardView bottomsheetdialogbox=view.findViewById(R.id.weather_box);
        bottomsheetdialogbox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                weather_bottomsheet_dialog weatherBottomsheetDialog=new weather_bottomsheet_dialog();
                weatherBottomsheetDialog.show(getActivity().getSupportFragmentManager(),"Botomsheet");

            }
        });

        Log.d("ddddd","home java file");
        TextView txttemprature=view.findViewById(R.id.weather_temprature);
        TextView txtwindspeed=view.findViewById(R.id.weather_wind);
        TextView txtcity=view.findViewById(R.id.weather_city);
        TextView txtcountry=view.findViewById(R.id.weather_country);
        TextView nodata=view.findViewById(R.id.nodata);

        String URL_NAME="https://api.openweathermap.org/data/2.5/weather?q="+currentcity+"&appid=40b85e8c44be9d00a5b63a2c042b1f0d";

        JsonObjectRequest jsonObjectRequest=new JsonObjectRequest(URL_NAME, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                try {
                    Double strtemprature=response.getJSONObject("main").getDouble("temp");
                    String strwindspeed=response.getJSONObject("wind").getString("speed");
                    String strcurrentcity=response.getString("name");
                    String strcountry=response.getJSONObject("sys").getString("country");
                    String strdescription="";
                    String strdeg=response.getJSONObject("wind").getString("deg");
                    String strgust=response.getJSONObject("wind").getString("deg");
                    String strpressure=response.getJSONObject("main").getString("pressure");
                    String strhumidity=response.getJSONObject("main").getString("humidity");
                    String strsunset=response.getJSONObject("sys").getString("sunset");
                    String strsunrise=response.getJSONObject("sys").getString("sunrise");


                    Double temprature=Double.parseDouble(String.valueOf(strtemprature))-272;

                    txttemprature.setText(temprature.toString().substring(0,2)+"°c");
                    txtwindspeed.setText(strwindspeed);
                    txtcity.setText(strcurrentcity);
                    txtcountry.setText(strcountry);

                    Log.d("tttt","temp :"+temprature + "/ wind :"+strwindspeed+"  / city : "+strcurrentcity+"  / deg :"+strdeg+"  / gust :"+ strgust+" /  pressure and huminity : "+strpressure+" and "+strhumidity+"  / sun :"+strsunrise+" ... "+strsunset);
                }
                catch (Exception e){
                    Log.d("dddddd","try catch ::"+e.toString());
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("dddddd","error ::"+error.toString());
            }
        });
        RequestQueue requestQueue= Volley.newRequestQueue(getContext());
        requestQueue.add(jsonObjectRequest);




//        ---------------------------------------------- post recycler view ---------------------------------
        ArrayList<Model_post> arrmodelpost=new ArrayList<>();
        RecyclerView postrecyclerview=view.findViewById(R.id.news_recyclerview);


        post_Adapter postAdapter=new post_Adapter(arrmodelpost,getContext(),getActivity());
        LinearLayoutManager layoutManager=new LinearLayoutManager(getContext());
        layoutManager.setReverseLayout(true);
        postrecyclerview.setLayoutManager(layoutManager);

        postrecyclerview.setAdapter(postAdapter);

        FirebaseDatabase database=FirebaseDatabase.getInstance();
        database.getReference().child("Posts").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
               if (snapshot.exists()){
                   arrmodelpost.clear();
                   for(DataSnapshot dataSnapshot:snapshot.getChildren()){
                       Model_post model_post=dataSnapshot.getValue(Model_post.class);
                       if(model_post.getPoststatus().equalsIgnoreCase("Active")){
                           arrmodelpost.add(model_post);
                       }
                       postAdapter.notifyDataSetChanged();
                   }
                   postAdapter.notifyDataSetChanged();


                   shimmerFrameLayout.stopShimmer();
                   shimmerFrameLayout.setVisibility(View.GONE);
                   postrecyclerview.setVisibility(View.VISIBLE);
                   nodata.setVisibility(View.INVISIBLE);
               }
               else {shimmerFrameLayout.stopShimmer();
                   shimmerFrameLayout.setVisibility(View.GONE);
                   postrecyclerview.setVisibility(View.VISIBLE);
                   nodata.setVisibility(View.VISIBLE);
               }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Please check your connection", Toast.LENGTH_SHORT).show();
            }
        });



//        ---------------------------------------------- END ---------------------------------





        return view;
    }
}

class weathermmmm{
    String id,main,description,icon;

    public weathermmmm(String id, String main, String description, String icon) {
        this.id = id;
        this.main = main;
        this.description = description;
        this.icon = icon;
    }

    public weathermmmm() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMain() {
        return main;
    }

    public void setMain(String main) {
        this.main = main;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}