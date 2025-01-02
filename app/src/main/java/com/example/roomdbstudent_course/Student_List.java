package com.example.roomdbstudent_course;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roomdbstudent_course.MyViewModel;
import com.example.roomdbstudent_course.R;



public class Student_List extends AppCompatActivity {

    private StudentAdapter studentAdapter;

    private RecyclerView studentRecyclerView;

    private MyViewModel myViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        studentRecyclerView = findViewById(R.id.studentRecyclerView);
        studentRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);


        myViewModel.getAllStudents().observe(this, students -> {
            studentAdapter = new StudentAdapter(students);



            studentAdapter.setOnItemClickListener(student -> {

                //Toast.makeText(this, "Clicked: " + student.getName(), Toast.LENGTH_SHORT).show();


                 Intent intent = new Intent(Student_List.this, StudentDetail.class);
                 intent.putExtra("studentId", student.getId());
                 startActivity(intent);
            });

            studentRecyclerView.setAdapter(studentAdapter);
        });
    }
}