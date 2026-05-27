package com.example.practical13;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private EditText inputData;
    private TextView displayData;
    private Button saveBtn, loadBtn, clearBtn;
    private static final String FILE_NAME = "mydata.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        inputData = findViewById(R.id.inputData);
        displayData = findViewById(R.id.displayData);
        saveBtn = findViewById(R.id.saveBtn);
        loadBtn = findViewById(R.id.loadBtn);
        clearBtn = findViewById(R.id.clearBtn);

        // Save button click
        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });

        // Load button click
        loadBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });

        // Clear button click
        clearBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData.setText("");
                displayData.setText("");
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Method to save data to internal storage
    private void saveData() {
        String data = inputData.getText().toString().trim();

        if (data.isEmpty()) {
            Toast.makeText(this, "Please enter some data", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE);
            fos.write(data.getBytes());
            fos.close();
            Toast.makeText(this, "Data saved successfully!", Toast.LENGTH_SHORT).show();
            inputData.setText("");
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error saving data", Toast.LENGTH_SHORT).show();
        }
    }

    // Method to load data from internal storage
    private void loadData() {
        try {
            FileInputStream fis = openFileInput(FILE_NAME);
            StringBuilder stringBuilder = new StringBuilder();
            int character;

            while ((character = fis.read()) != -1) {
                stringBuilder.append((char) character);
            }

            fis.close();

            String loadedData = stringBuilder.toString();
            if (loadedData.isEmpty()) {
                displayData.setText("No data found!");
                Toast.makeText(this, "No data to load", Toast.LENGTH_SHORT).show();
            } else {
                displayData.setText(loadedData);
                Toast.makeText(this, "Data loaded successfully!", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            displayData.setText("No data found!");
            Toast.makeText(this, "No saved data found", Toast.LENGTH_SHORT).show();
        }
    }
}