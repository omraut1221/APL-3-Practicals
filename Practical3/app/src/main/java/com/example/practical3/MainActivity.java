package com.example.practical3;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName, etRoll, etBranch;
    Button btnAdd;

    TextView tvLast;

    ListView listView;
    GridView gridView;

    ArrayList<String> studentList;
    ArrayList<String> summaryList;

    ArrayAdapter<String> listAdapter;
    ArrayAdapter<String> gridAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hide ActionBar
        if(getSupportActionBar() != null){
            getSupportActionBar().hide();
        }

        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);
        etBranch = findViewById(R.id.etBranch);

        btnAdd = findViewById(R.id.btnAdd);

        tvLast = findViewById(R.id.tvLast);

        listView = findViewById(R.id.listView);
        gridView = findViewById(R.id.gridView);

        studentList = new ArrayList<>();
        summaryList = new ArrayList<>();

        listAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                studentList
        );

        gridAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                summaryList
        );

        listView.setAdapter(listAdapter);
        gridView.setAdapter(gridAdapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String roll = etRoll.getText().toString();
                String branch = etBranch.getText().toString();

                if(name.isEmpty() || roll.isEmpty() || branch.isEmpty()){
                    Toast.makeText(MainActivity.this,
                            "Please enter all details",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                String student =
                        "Name: " + name +
                                "\nRoll: " + roll +
                                "\nBranch: " + branch;

                studentList.add(student);

                // Update Last Student
                tvLast.setText(student);

                // Update ListView
                listAdapter.notifyDataSetChanged();

                // Update GridView Summary
                summaryList.clear();
                summaryList.add("Total Students");
                summaryList.add(String.valueOf(studentList.size()));

                gridAdapter.notifyDataSetChanged();

                // Clear fields
                etName.setText("");
                etRoll.setText("");
                etBranch.setText("");

                Toast.makeText(MainActivity.this,
                        "Student Added",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}