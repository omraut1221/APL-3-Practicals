package com.example.practical14;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Database Helper
    private DatabaseHelper dbHelper;

    // UI Components
    private EditText nameInput, ageInput, courseInput;
    private Button addBtn, updateBtn, deleteBtn, viewAllBtn;
    private ListView studentList;
    private TextView selectedIdText;
    private Spinner actionSpinner;

    // Selected student ID for update/delete
    private int selectedStudentId = -1;
    private ArrayList<Student> studentsList;
    private ArrayAdapter<String> listAdapter;
    private ArrayList<String> displayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Database Helper
        dbHelper = new DatabaseHelper(this);

        // Initialize UI Components
        nameInput = findViewById(R.id.nameInput);
        ageInput = findViewById(R.id.ageInput);
        courseInput = findViewById(R.id.courseInput);
        addBtn = findViewById(R.id.addBtn);
        updateBtn = findViewById(R.id.updateBtn);
        deleteBtn = findViewById(R.id.deleteBtn);
        viewAllBtn = findViewById(R.id.viewAllBtn);
        studentList = findViewById(R.id.studentList);
        selectedIdText = findViewById(R.id.selectedIdText);
        actionSpinner = findViewById(R.id.actionSpinner);

        // Setup Spinner
        setupSpinner();

        // Add Student
        addBtn.setOnClickListener(v -> addStudent());

        // Update Student
        updateBtn.setOnClickListener(v -> updateStudent());

        // Delete Student
        deleteBtn.setOnClickListener(v -> deleteStudent());

        // View All Students
        viewAllBtn.setOnClickListener(v -> viewAllStudents());

        // ListView Item Click - Select student for update/delete
        studentList.setOnItemClickListener((parent, view, position, id) -> {
            Student student = studentsList.get(position);
            selectedStudentId = student.getId();
            selectedIdText.setText("Selected ID: " + selectedStudentId);

            // Fill form with selected student data
            nameInput.setText(student.getName());
            ageInput.setText(String.valueOf(student.getAge()));
            courseInput.setText(student.getCourse());

            Toast.makeText(MainActivity.this, "Selected: " + student.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    private void setupSpinner() {
        String[] actions = {"Select Action", "Add", "Update", "Delete", "View All"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, actions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        actionSpinner.setAdapter(spinnerAdapter);

        actionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                switch (position) {
                    case 1: // Add
                        addStudent();
                        break;
                    case 2: // Update
                        updateStudent();
                        break;
                    case 3: // Delete
                        deleteStudent();
                        break;
                    case 4: // View All
                        viewAllStudents();
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    // CREATE - Add new student
    private void addStudent() {
        String name = nameInput.getText().toString().trim();
        String ageStr = ageInput.getText().toString().trim();
        String course = courseInput.getText().toString().trim();

        if (name.isEmpty() || ageStr.isEmpty() || course.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);

        boolean inserted = dbHelper.addStudent(name, age, course);

        if (inserted) {
            Toast.makeText(this, "Student Added Successfully!", Toast.LENGTH_SHORT).show();
            clearForm();
            viewAllStudents();
        } else {
            Toast.makeText(this, "Failed to add student", Toast.LENGTH_SHORT).show();
        }
    }

    // READ - View all students
    private void viewAllStudents() {
        studentsList = dbHelper.getAllStudents();
        displayList = new ArrayList<>();

        if (studentsList.isEmpty()) {
            displayList.add("No students found");
            Toast.makeText(this, "No students in database", Toast.LENGTH_SHORT).show();
        } else {
            for (Student student : studentsList) {
                displayList.add("ID: " + student.getId() + " | " + student.getName() +
                        " | Age: " + student.getAge() + " | " + student.getCourse());
            }
            Toast.makeText(this, studentsList.size() + " students found", Toast.LENGTH_SHORT).show();
        }

        listAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        studentList.setAdapter(listAdapter);
    }

    // UPDATE - Update existing student
    private void updateStudent() {
        if (selectedStudentId == -1) {
            Toast.makeText(this, "Please select a student from list first", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = nameInput.getText().toString().trim();
        String ageStr = ageInput.getText().toString().trim();
        String course = courseInput.getText().toString().trim();

        if (name.isEmpty() || ageStr.isEmpty() || course.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);

        boolean updated = dbHelper.updateStudent(selectedStudentId, name, age, course);

        if (updated) {
            Toast.makeText(this, "Student Updated Successfully!", Toast.LENGTH_SHORT).show();
            clearForm();
            selectedStudentId = -1;
            selectedIdText.setText("Selected ID: None");
            viewAllStudents();
        } else {
            Toast.makeText(this, "Failed to update student", Toast.LENGTH_SHORT).show();
        }
    }

    // DELETE - Delete student
    private void deleteStudent() {
        if (selectedStudentId == -1) {
            Toast.makeText(this, "Please select a student from list first", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean deleted = dbHelper.deleteStudent(selectedStudentId);

        if (deleted) {
            Toast.makeText(this, "Student Deleted Successfully!", Toast.LENGTH_SHORT).show();
            clearForm();
            selectedStudentId = -1;
            selectedIdText.setText("Selected ID: None");
            viewAllStudents();
        } else {
            Toast.makeText(this, "Failed to delete student", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearForm() {
        nameInput.setText("");
        ageInput.setText("");
        courseInput.setText("");
    }
}