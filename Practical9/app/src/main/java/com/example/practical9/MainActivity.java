package com.example.practical9;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinner;
    private Button alertBtn, popupBtn, toastBtn;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        spinner = findViewById(R.id.spinner);
        alertBtn = findViewById(R.id.alertBtn);
        popupBtn = findViewById(R.id.popupBtn);
        toastBtn = findViewById(R.id.toastBtn);
        resultText = findViewById(R.id.resultText);

        // Setup Spinner
        setupSpinner();

        // Setup Alert Button
        alertBtn.setOnClickListener(v -> showAlert());

        // Setup Popup Button
        popupBtn.setOnClickListener(v -> showPopup(v));

        // Setup Toast Button
        toastBtn.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "This is a Toast!", Toast.LENGTH_SHORT).show();
            resultText.setText("Toast shown");
        });
    }

    private void setupSpinner() {
        String[] items = {"Select", "Option 1", "Option 2", "Option 3"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    String selected = items[position];
                    Toast.makeText(MainActivity.this, "Selected: " + selected, Toast.LENGTH_SHORT).show();
                    resultText.setText("Spinner: " + selected);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void showAlert() {
        new AlertDialog.Builder(this)
                .setTitle("Alert")
                .setMessage("Do you want to continue?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    Toast.makeText(this, "Yes clicked", Toast.LENGTH_SHORT).show();
                    resultText.setText("Alert: Yes clicked");
                })
                .setNegativeButton("No", (dialog, which) -> {
                    Toast.makeText(this, "No clicked", Toast.LENGTH_SHORT).show();
                    resultText.setText("Alert: No clicked");
                })
                .show();
    }

    private void showPopup(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenu().add("Edit");
        popup.getMenu().add("Delete");
        popup.getMenu().add("Refresh");

        popup.setOnMenuItemClickListener(item -> {
            String selected = item.getTitle().toString();
            Toast.makeText(this, selected + " clicked", Toast.LENGTH_SHORT).show();
            resultText.setText("Popup: " + selected);
            return true;
        });

        popup.show();
    }
}