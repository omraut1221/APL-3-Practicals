package com.example.practical12;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "demo_channel";
    private static final int NOTIFICATION_ID = 1;

    private EditText titleInput, messageInput;
    private Button showNotificationBtn, showDefaultBtn;
    private NotificationManager notificationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        titleInput = findViewById(R.id.titleInput);
        messageInput = findViewById(R.id.messageInput);
        showNotificationBtn = findViewById(R.id.showNotificationBtn);
        showDefaultBtn = findViewById(R.id.showDefaultBtn);

        // Create notification channel (required for Android 8.0 and above)
        createNotificationChannel();

        // Show custom notification button
        showNotificationBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            String message = messageInput.getText().toString().trim();

            if (title.isEmpty() || message.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter both title and message", Toast.LENGTH_SHORT).show();
            } else {
                showNotification(title, message);
            }
        });

        // Show default notification button
        showDefaultBtn.setOnClickListener(v -> {
            showNotification("Welcome to Practical 12", "This is a simple notification demo!");
            titleInput.setText("");
            messageInput.setText("");
        });
    }

    private void createNotificationChannel() {
        notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        // For Android 8.0 (API 26) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Demo Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            channel.setDescription("Channel for demonstration notifications");
            notificationManager.createNotificationChannel(channel);
        }
    }

    private void showNotification(String title, String message) {
        // Create intent to open app when notification is clicked
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Build the notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);

        // Show the notification
        notificationManager.notify(NOTIFICATION_ID, builder.build());

        Toast.makeText(this, "Notification sent!", Toast.LENGTH_SHORT).show();
    }
}