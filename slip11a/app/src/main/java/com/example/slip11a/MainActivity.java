package com.example.slip11a;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText n1, n2;
    Button pwr, avg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        n1 = findViewById(R.id.num1);
        n2 = findViewById(R.id.num2);
        pwr = findViewById(R.id.btnPower);
        avg = findViewById(R.id.btnAverage);

        pwr.setOnClickListener(v -> calculate("Power"));
        avg.setOnClickListener(v -> calculate("Average"));
    }

    private void calculate(String type) {
        String s1 = n1.getText().toString();
        String s2 = n2.getText().toString();

        // Error Handling: Check if fields are empty
        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        double val1 = Double.parseDouble(s1);
        double val2 = Double.parseDouble(s2);
        double result;

        if (type.equals("Power")) {
            result = Math.pow(val1, val2);
        } else {
            result = (val1 + val2) / 2;
        }

        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("res_value", result);
        intent.putExtra("res_type", type);
        startActivity(intent);
    }
}