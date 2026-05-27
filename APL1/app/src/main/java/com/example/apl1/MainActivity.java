package com.example.apl1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etId, etPassword;
    private Button btnLogin;

    // Hardcoded credentials
    private final String VALID_ID = "student123";
    private final String VALID_PASS = "pass123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        etId = findViewById(R.id.etId);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Login button click
        btnLogin.setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {

        String id = etId.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(id)) {
            etId.setError("Enter ID");
            etId.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(pass)) {
            etPassword.setError("Enter Password");
            etPassword.requestFocus();
            return;
        }

        // Authentication
        if (id.equals(VALID_ID) && pass.equals(VALID_PASS)) {
            Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, RegistrationActivity.class);
            startActivity(intent);

            // Optional: finish so user can't go back
            finish();

        } else {
            Toast.makeText(MainActivity.this, "Invalid ID or Password", Toast.LENGTH_SHORT).show();
        }
    }
}