package com.example.apl1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone;
    RadioGroup radioGroup;
    CheckBox cbSports, cbMusic, cbReading, cbCoding;
    ToggleButton toggleHostel;
    Button btnSubmit, btnLogout;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        radioGroup = findViewById(R.id.radioGroup);

        cbSports = findViewById(R.id.cbSports);
        cbMusic = findViewById(R.id.cbMusic);
        cbReading = findViewById(R.id.cbReading);
        cbCoding = findViewById(R.id.cbCoding);

        toggleHostel = findViewById(R.id.toggleHostel);

        btnSubmit = findViewById(R.id.btnSubmit);
        btnLogout = findViewById(R.id.btnLogout);
        tvResult = findViewById(R.id.tvResult);

        btnSubmit.setOnClickListener(v -> submitForm());
        btnLogout.setOnClickListener(v -> logout());
    }

    private void submitForm() {

        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();

        if (TextUtils.isEmpty(name)) {
            etName.setError("Enter Name");
            return;
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Enter Email");
            return;
        }

        if (TextUtils.isEmpty(phone)) {
            etPhone.setError("Enter Phone");
            return;
        }

        int selectedId = radioGroup.getCheckedRadioButtonId();
        RadioButton selectedGender = findViewById(selectedId);
        String gender = selectedGender != null ? selectedGender.getText().toString() : "Not Selected";

        String hobbies = "";
        if (cbSports.isChecked()) hobbies += "Sports ";
        if (cbMusic.isChecked()) hobbies += "Music ";
        if (cbReading.isChecked()) hobbies += "Reading ";
        if (cbCoding.isChecked()) hobbies += "Coding ";

        String hostel = toggleHostel.isChecked() ? "Yes" : "No";

        // DISPLAY ON SAME SCREEN
        String result =
                "Name: " + name +
                        "\nEmail: " + email +
                        "\nPhone: " + phone +
                        "\nGender: " + gender +
                        "\nHobbies: " + hobbies +
                        "\nHostel: " + hostel;

        tvResult.setText(result);
    }

    private void logout() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}