package com.anghan.agriscience;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

public class process_dialog extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_process_dialog);
        getWindow().setFlags(WindowManager.LayoutParams.TYPE_SYSTEM_DIALOG,WindowManager.LayoutParams.TYPE_SYSTEM_DIALOG);

        WindowManager.LayoutParams params=getWindow().getAttributes();
    }
}