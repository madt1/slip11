package com.example.slip11b;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        final EditText etInput = findViewById(R.id.etInput);
        final EditText etOutput = findViewById(R.id.etOutput);
        final RadioGroup rgOptions = findViewById(R.id.rgOptions);
        Button btnClick = findViewById(R.id.btnClick);

        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputStr = etInput.getText().toString();

                if (inputStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter a string", Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedId = rgOptions.getCheckedRadioButtonId();
                String result = "";

                if (selectedId == R.id.rbUpper) {
                    result = inputStr.toUpperCase();
                }
                else if (selectedId == R.id.rbLower) {
                    result = inputStr.toLowerCase();
                }
                else if (selectedId == R.id.rbRight5) {
                    if (inputStr.length() >= 5) {
                        result = inputStr.substring(inputStr.length() - 5);
                    } else {
                        result = inputStr;
                    }
                }
                else if (selectedId == R.id.rbLeft5) {
                    if (inputStr.length() >= 5) {
                        result = inputStr.substring(0, 5);
                    } else {
                        result = inputStr;
                    }
                }
                else {
                    Toast.makeText(MainActivity.this, "Select an option", Toast.LENGTH_SHORT).show();
                    return;
                }

                etOutput.setText(result);
            }
        });
    }
}