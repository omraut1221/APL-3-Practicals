package com.example.practical8;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone;
    RadioGroup radioGroup;
    CheckBox cbJava, cbAndroid, cbPython;
    ToggleButton toggleNotify;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // connect UI elements
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);

        radioGroup = findViewById(R.id.radioGroup);

        cbJava = findViewById(R.id.cbJava);
        cbAndroid = findViewById(R.id.cbAndroid);
        cbPython = findViewById(R.id.cbPython);

        toggleNotify = findViewById(R.id.toggleNotify);

        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String phone = etPhone.getText().toString();

            String gender = "Not Selected";
            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId != -1) {
                RadioButton rb = findViewById(selectedId);
                gender = rb.getText().toString();
            }

            String skills = "";

            if (cbJava.isChecked())
                skills += "Java ";

            if (cbAndroid.isChecked())
                skills += "Android ";

            if (cbPython.isChecked())
                skills += "Python ";

            String notification = toggleNotify.isChecked() ? "Enabled" : "Disabled";

            String result =
                    "Name: " + name +
                            "\nEmail: " + email +
                            "\nPhone: " + phone +
                            "\nGender: " + gender +
                            "\nSkills: " + skills +
                            "\nNotifications: " + notification;

            tvResult.setText(result);

            Toast.makeText(MainActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
        });
    }
}