package com.example.practical10;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private ProgressBar circularProgressBar;
    private ProgressBar horizontalProgressBar;
    private TextView ratingText;
    private TextView progressText;
    private Button startProgressBtn;
    private Button resetProgressBtn;

    private Handler handler = new Handler();
    private int progressStatus = 0;
    private Runnable progressRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        ratingBar = findViewById(R.id.ratingBar);
        circularProgressBar = findViewById(R.id.circularProgressBar);
        horizontalProgressBar = findViewById(R.id.horizontalProgressBar);
        ratingText = findViewById(R.id.ratingText);
        progressText = findViewById(R.id.progressText);
        startProgressBtn = findViewById(R.id.startProgressBtn);
        resetProgressBtn = findViewById(R.id.resetProgressBtn);

        // Set initial progress
        horizontalProgressBar.setProgress(0);
        horizontalProgressBar.setMax(100);
        circularProgressBar.setProgress(0);

        // RatingBar event handler
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                if (fromUser) {
                    String message = "Rating changed to: " + rating;
                    ratingText.setText("Your Rating: " + rating + " stars");
                    Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();

                    // Update progress based on rating (optional)
                    int progress = (int) (rating * 20); // 5 stars = 100%
                    horizontalProgressBar.setProgress(progress);
                    circularProgressBar.setProgress(progress);
                    progressText.setText("Progress: " + progress + "%");
                }
            }
        });

        // Start Progress Button event
        startProgressBtn.setOnClickListener(v -> startProgress());

        // Reset Progress Button event
        resetProgressBtn.setOnClickListener(v -> resetProgress());
    }

    private void startProgress() {
        // Reset progress first
        resetProgress();

        progressRunnable = new Runnable() {
            @Override
            public void run() {
                if (progressStatus < 100) {
                    progressStatus += 5;
                    horizontalProgressBar.setProgress(progressStatus);
                    circularProgressBar.setProgress(progressStatus);
                    progressText.setText("Progress: " + progressStatus + "%");

                    // Update rating based on progress
                    float newRating = progressStatus / 20.0f; // 100% = 5 stars
                    ratingBar.setRating(newRating);
                    ratingText.setText("Your Rating: " + String.format("%.1f", newRating) + " stars");

                    handler.postDelayed(this, 200); // Update every 200ms
                } else {
                    Toast.makeText(MainActivity.this, "Progress Complete!", Toast.LENGTH_SHORT).show();
                }
            }
        };

        handler.post(progressRunnable);
    }

    private void resetProgress() {
        if (progressRunnable != null) {
            handler.removeCallbacks(progressRunnable);
        }
        progressStatus = 0;
        horizontalProgressBar.setProgress(0);
        circularProgressBar.setProgress(0);
        progressText.setText("Progress: 0%");
        ratingBar.setRating(0);
        ratingText.setText("Your Rating: 0 stars");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && progressRunnable != null) {
            handler.removeCallbacks(progressRunnable);
        }
    }
}