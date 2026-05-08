package com.example.slip11a;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tv = findViewById(R.id.tvResult);

        // Retrieve data
        double result = getIntent().getDoubleExtra("res_value", 0);
        String type = getIntent().getStringExtra("res_type");

        tv.setText(type + " Result: " + result);
    }
}