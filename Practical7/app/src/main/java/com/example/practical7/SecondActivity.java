package com.example.practical7;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvMessage;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        if(getSupportActionBar()!=null){
            getSupportActionBar().hide();
        }

        tvMessage = findViewById(R.id.tvMessage);
        btnBack = findViewById(R.id.btnBack);

        String name = getIntent().getStringExtra("username");

        tvMessage.setText("Hello " + name);

        btnBack.setOnClickListener(v -> finish());
    }
}