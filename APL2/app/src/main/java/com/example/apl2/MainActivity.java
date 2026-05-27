package com.example.apl2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private static final String VALID_STUDENT_ID = "student123";
    private static final String VALID_PASSWORD   = "pass123";

    private TextInputLayout   tilStudentId;
    private TextInputLayout   tilPassword;
    private TextInputEditText etStudentId;
    private TextInputEditText etPassword;
    private Button            btnLogin;
    private CardView          cardLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initViews();
        animateCard();
        setupLoginButton();
    }

    private void initViews() {
        tilStudentId = findViewById(R.id.tilStudentId);
        tilPassword  = findViewById(R.id.tilPassword);
        etStudentId  = findViewById(R.id.etStudentId);
        etPassword   = findViewById(R.id.etPassword);
        btnLogin     = findViewById(R.id.btnLogin);
        cardLogin    = findViewById(R.id.cardLogin);
    }

    private void animateCard() {
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        cardLogin.startAnimation(slideUp);
    }

    private void setupLoginButton() {
        btnLogin.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                    .withEndAction(() ->
                            v.animate().scaleX(1f).scaleY(1f).setDuration(80).start())
                    .start();
            attemptLogin();
        });
    }

    private void attemptLogin() {
        tilStudentId.setError(null);
        tilPassword.setError(null);

        String studentId = etStudentId.getText() != null
                ? etStudentId.getText().toString().trim() : "";
        String password  = etPassword.getText() != null
                ? etPassword.getText().toString().trim() : "";

        boolean hasError = false;

        if (TextUtils.isEmpty(studentId)) {
            tilStudentId.setError("Student ID is required");
            hasError = true;
        }
        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("Password is required");
            hasError = true;
        }
        if (hasError) return;

        if (studentId.equals(VALID_STUDENT_ID) && password.equals(VALID_PASSWORD)) {
            Toast.makeText(this, "Login successful! Welcome 🎓", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, RegistrationActivity.class);
            intent.putExtra(Constants.EXTRA_STUDENT_ID, studentId);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        } else {
            if (!studentId.equals(VALID_STUDENT_ID)) tilStudentId.setError("Invalid Student ID");
            if (!password.equals(VALID_PASSWORD))    tilPassword.setError("Incorrect password");
            Animation shake = AnimationUtils.loadAnimation(this, R.anim.shake);
            cardLogin.startAnimation(shake);
        }
    }
}