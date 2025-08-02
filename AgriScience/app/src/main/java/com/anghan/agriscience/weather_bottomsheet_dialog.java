package com.anghan.agriscience;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import org.json.JSONObject;

public class weather_bottomsheet_dialog extends BottomSheetDialogFragment {


    public weather_bottomsheet_dialog() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_weather_bottomsheet_dialog, container, false);
        Button btnchangecity=view.findViewById(R.id.btncngcity);
        EditText txtcity=view.findViewById(R.id.txtcity);
        btnchangecity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strcity=txtcity.getText().toString();
                if (!strcity.equals("")){
                    SharedPreferences sharedPreferences = getActivity().getSharedPreferences("agriscience", Context.MODE_PRIVATE);
                    SharedPreferences.Editor myEdit = sharedPreferences.edit();
                    myEdit.putString("agriscience_weathercity",strcity);
                    myEdit.commit();
                    dismiss();
                }
            }
        });
        SharedPreferences sharedPreferences=getActivity().getSharedPreferences("agriscience", Context.MODE_PRIVATE);
        String currentcity=sharedPreferences.getString("agriscience_weathercity","india");


        TextView txttemrature=view.findViewById(R.id.weather_teprature);

        TextView txtwindspeed=view.findViewById(R.id.weather_windspeed);
        TextView txt_city=view.findViewById(R.id.weather_city);
        TextView txtcountry=view.findViewById(R.id.weather_country);
        TextView txtpressure=view.findViewById(R.id.weather_pressure);
        TextView txthumidity=view.findViewById(R.id.weather_humidity);
        TextView txtwind_speed=view.findViewById(R.id.weather_speed);
        TextView txtdeg=view.findViewById(R.id.weather_deg);
        TextView txtgust=view.findViewById(R.id.weather_gust);
        TextView txtsunrise=view.findViewById(R.id.weather_sunrise);
        TextView txtsunset=view.findViewById(R.id.weather_sunset);
        TextView txt_country=view.findViewById(R.id.weathercountry);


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
                    Log.d("bottom sheet weather","weather :: "+temprature.toString());
                    txttemrature.setText(temprature.toString().substring(0,2)+"°c");
                    txtwindspeed.setText(strwindspeed);
                    txt_city.setText(strcurrentcity);
                    txtcountry.setText(strcountry);
                    txtpressure.setText(strpressure);
                    txthumidity.setText(strhumidity);
                    txtwind_speed.setText(strwindspeed);
                    txtdeg.setText(strdeg);
                    txtgust.setText(strgust);
                    txtsunrise.setText(strsunrise);
                    txtsunset.setText(strsunset);
                    txt_country.setText(strcountry);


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





        return view;
    }
}