package com.example.apl2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class RegistrationActivity extends AppCompatActivity {

    private TextInputLayout   tilFullName, tilEmail, tilPhone;
    private TextInputEditText etFullName, etEmail, etPhone;
    private RadioGroup        rgGender;
    private RadioButton       rbMale, rbFemale, rbOther;
    private CheckBox          cbSports, cbMusic, cbReading, cbCoding;
    private ToggleButton      toggleHostel;
    private Button            btnSubmit, btnLogout;
    private String            studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        studentId = getIntent().getStringExtra(Constants.EXTRA_STUDENT_ID);
        setupToolbar();
        initViews();
        setupButtons();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null)
            getSupportActionBar().setTitle("Student Registration");
    }

    private void initViews() {
        tilFullName  = findViewById(R.id.tilFullName);
        tilEmail     = findViewById(R.id.tilEmail);
        tilPhone     = findViewById(R.id.tilPhone);
        etFullName   = findViewById(R.id.etFullName);
        etEmail      = findViewById(R.id.etEmail);
        etPhone      = findViewById(R.id.etPhone);
        rgGender     = findViewById(R.id.rgGender);
        rbMale       = findViewById(R.id.rbMale);
        rbFemale     = findViewById(R.id.rbFemale);
        rbOther      = findViewById(R.id.rbOther);
        cbSports     = findViewById(R.id.cbSports);
        cbMusic      = findViewById(R.id.cbMusic);
        cbReading    = findViewById(R.id.cbReading);
        cbCoding     = findViewById(R.id.cbCoding);
        toggleHostel = findViewById(R.id.toggleHostel);
        btnSubmit    = findViewById(R.id.btnSubmit);
        btnLogout    = findViewById(R.id.btnLogout);

        TextView tvStudentId = findViewById(R.id.tvStudentId);
        if (tvStudentId != null) tvStudentId.setText("ID: " + studentId);
    }

    private void setupButtons() {
        btnSubmit.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                    .withEndAction(() ->
                            v.animate().scaleX(1f).scaleY(1f).setDuration(80).start())
                    .start();
            validateAndSubmit();
        });
        btnLogout.setOnClickListener(v -> confirmLogout());
    }

    private void validateAndSubmit() {
        tilFullName.setError(null);
        tilEmail.setError(null);
        tilPhone.setError(null);

        String fullName = getText(etFullName);
        String email    = getText(etEmail);
        String phone    = getText(etPhone);
        boolean hasError = false;

        if (TextUtils.isEmpty(fullName)) {
            tilFullName.setError("Full name is required");
            hasError = true;
        } else if (fullName.length() < 3) {
            tilFullName.setError("Name must be at least 3 characters");
            hasError = true;
        }

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError("Email is required");
            hasError = true;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError("Enter a valid email address");
            hasError = true;
        }

        if (TextUtils.isEmpty(phone)) {
            tilPhone.setError("Phone number is required");
            hasError = true;
        } else if (!phone.matches("\\d{10}")) {
            tilPhone.setError("Enter a valid 10-digit phone number");
            hasError = true;
        }

        if (rgGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
            hasError = true;
        }

        if (!cbSports.isChecked() && !cbMusic.isChecked()
                && !cbReading.isChecked() && !cbCoding.isChecked()) {
            Toast.makeText(this, "Please select at least one hobby/skill", Toast.LENGTH_SHORT).show();
            hasError = true;
        }

        if (hasError) return;
        submitForm(fullName, email, phone);
    }

    private void submitForm(String fullName, String email, String phone) {
        String gender = "Not specified";
        int gId = rgGender.getCheckedRadioButtonId();
        if      (gId == R.id.rbMale)   gender = "Male";
        else if (gId == R.id.rbFemale) gender = "Female";
        else if (gId == R.id.rbOther)  gender = "Other";

        List<String> hobbies = new ArrayList<>();
        if (cbSports.isChecked())  hobbies.add("Sports");
        if (cbMusic.isChecked())   hobbies.add("Music");
        if (cbReading.isChecked()) hobbies.add("Reading");
        if (cbCoding.isChecked())  hobbies.add("Coding");
        String hobbiesStr = String.join(", ", hobbies);

        String hostel = toggleHostel.isChecked() ? "Required" : "Not Required";

        Intent intent = new Intent(this, DetailsActivity.class);
        intent.putExtra(Constants.EXTRA_STUDENT_ID, studentId);
        intent.putExtra(Constants.EXTRA_FULL_NAME,  fullName);
        intent.putExtra(Constants.EXTRA_EMAIL,      email);
        intent.putExtra(Constants.EXTRA_PHONE,      phone);
        intent.putExtra(Constants.EXTRA_GENDER,     gender);
        intent.putExtra(Constants.EXTRA_HOBBIES,    hobbiesStr);
        intent.putExtra(Constants.EXTRA_HOSTEL,     hostel);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (d, w) -> performLogout())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void performLogout() {
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}