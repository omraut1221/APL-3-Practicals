package com.example.apl2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailsActivity extends AppCompatActivity {

    private TextView tvDetailStudentId, tvDetailName, tvDetailEmail;
    private TextView tvDetailPhone, tvDetailGender, tvDetailHobbies, tvDetailHostel;
    private Button   btnBackToForm, btnLogoutDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);
        setupToolbar();
        initViews();
        populateData();
        setupButtons();
        animateCards();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Registration Summary");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private void initViews() {
        tvDetailStudentId = findViewById(R.id.tvDetailStudentId);
        tvDetailName      = findViewById(R.id.tvDetailName);
        tvDetailEmail     = findViewById(R.id.tvDetailEmail);
        tvDetailPhone     = findViewById(R.id.tvDetailPhone);
        tvDetailGender    = findViewById(R.id.tvDetailGender);
        tvDetailHobbies   = findViewById(R.id.tvDetailHobbies);
        tvDetailHostel    = findViewById(R.id.tvDetailHostel);
        btnBackToForm     = findViewById(R.id.btnBackToForm);
        btnLogoutDetails  = findViewById(R.id.btnLogoutDetails);
    }

    private void populateData() {
        Intent i = getIntent();
        tvDetailStudentId.setText(i.getStringExtra(Constants.EXTRA_STUDENT_ID));
        tvDetailName     .setText(i.getStringExtra(Constants.EXTRA_FULL_NAME));
        tvDetailEmail    .setText(i.getStringExtra(Constants.EXTRA_EMAIL));
        tvDetailPhone    .setText(i.getStringExtra(Constants.EXTRA_PHONE));
        tvDetailGender   .setText(i.getStringExtra(Constants.EXTRA_GENDER));
        tvDetailHobbies  .setText(i.getStringExtra(Constants.EXTRA_HOBBIES));
        tvDetailHostel   .setText(i.getStringExtra(Constants.EXTRA_HOSTEL));
    }

    private void setupButtons() {
        btnBackToForm.setOnClickListener(v -> {
            onBackPressed();
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        });
        btnLogoutDetails.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });
    }

    private void animateCards() {
        int delay = 0;
        int[] cardIds = { R.id.cardHeader, R.id.cardPersonal, R.id.cardProfile, R.id.cardActions };
        for (int id : cardIds) {
            View card = findViewById(id);
            if (card != null) {
                card.setAlpha(0f);
                card.animate().alpha(1f).setStartDelay(delay).setDuration(350).start();
                delay += 120;
            }
        }
    }
}