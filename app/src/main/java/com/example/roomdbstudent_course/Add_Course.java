package com.example.roomdbstudent_course;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

public class Add_Course extends AppCompatActivity {

    private EditText courseNameEditText, noOfStudentsEditText;
    private Button saveCourseButton;
    private MyViewModel myViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_course);

        courseNameEditText = findViewById(R.id.courseNameEditText);
        noOfStudentsEditText = findViewById(R.id.noOfStudentsEditText);
        saveCourseButton = findViewById(R.id.saveCourseButton);

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        saveCourseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCourse();
            }
        });



    }

    public void saveCourse(){
        String courseName = courseNameEditText.getText().toString();
        String noOfStudentsStr = noOfStudentsEditText.getText().toString();

        if (courseName.isEmpty() || noOfStudentsStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        int noOfStudents = Integer.parseInt(noOfStudentsStr);
        myViewModel.insertCourse(new Course(courseName, noOfStudents));
        Toast.makeText(this, "Course saved successfully", Toast.LENGTH_SHORT).show();
        finish();

    }

}