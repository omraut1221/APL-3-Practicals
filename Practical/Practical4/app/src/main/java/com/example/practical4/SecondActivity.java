package com.example.practical4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvResult;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        if(getSupportActionBar() != null){
            getSupportActionBar().hide();
        }

        tvResult = findViewById(R.id.tvResult);
        btnBack = findViewById(R.id.btnBack);

        String name = getIntent().getStringExtra("username");
        tvResult.setText("Hello, " + name + "!");

        // Back Button Logic
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish(); // closes SecondActivity and returns to MainActivity

            }
        });
    }
}