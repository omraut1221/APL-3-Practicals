package com.example.practical15;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView statusText, countText;
    private Button startBtn, resetBtn;
    private Handler handler = new Handler();
    private boolean isRunning = false;
    private int progress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        progressBar = findViewById(R.id.progressBar);
        statusText = findViewById(R.id.statusText);
        countText = findViewById(R.id.countText);
        startBtn = findViewById(R.id.startBtn);
        resetBtn = findViewById(R.id.resetBtn);

        progressBar.setMax(100);

        // Start button
        startBtn.setOnClickListener(v -> startTask());

        // Reset button
        resetBtn.setOnClickListener(v -> {
            isRunning = false;
            progress = 0;
            progressBar.setProgress(0);
            countText.setText("0%");
            statusText.setText("Ready");
            Toast.makeText(this, "Reset", Toast.LENGTH_SHORT).show();
        });
    }

    private void startTask() {
        if (isRunning) {
            Toast.makeText(this, "Task already running", Toast.LENGTH_SHORT).show();
            return;
        }

        isRunning = true;
        statusText.setText("Running...");

        // Background thread
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i <= 100; i++) {
                    if (!isRunning) break;

                    final int value = i;
                    progress = value;

                    // Update UI
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setProgress(value);
                            countText.setText(value + "%");
                        }
                    });

                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // Task complete
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress >= 100) {
                            statusText.setText("Completed!");
                            Toast.makeText(MainActivity.this, "Task Complete!", Toast.LENGTH_SHORT).show();
                        } else {
                            statusText.setText("Stopped");
                        }
                        isRunning = false;
                    }
                });
            }
        }).start();
    }
}