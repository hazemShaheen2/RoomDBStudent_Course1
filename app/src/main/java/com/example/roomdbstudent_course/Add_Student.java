package com.example.roomdbstudent_course;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import java.util.Calendar;
import java.util.Date;

public class Add_Student extends AppCompatActivity {

    private EditText nameEditText, departmentEditText;
    private Button dateOfBirthButton, addPhotoButton, saveStudentButton ;
    private Bitmap photo;
    private Date dateOfBirth;
    private MyViewModel myViewModel;

    ActivityResultLauncher<Intent> cameraActivityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>(){
                @Override
                public void onActivityResult(ActivityResult result) {

                    if (result.getResultCode() == RESULT_OK && result.getData() != null){
                        photo = (Bitmap) result.getData().getExtras().get("data");
                        Toast.makeText(Add_Student.this, "Photo added", Toast.LENGTH_SHORT).show();

                    }


                }
            });



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_student);


        nameEditText = findViewById(R.id.nameEditText);
        departmentEditText = findViewById(R.id.departmentEditText);
        dateOfBirthButton = findViewById(R.id.dateOfBirthButton);
        addPhotoButton = findViewById(R.id.addPhotoButton);
        saveStudentButton = findViewById(R.id.saveStudentButton);


        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);


        dateOfBirthButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();

            }
        });

        addPhotoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraActivityResultLauncher.launch(intent);

            }
        });

        saveStudentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveStudentData();
            }
        });






    }

    //Date Method

    private void showDatePickerDialog(){

        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                Calendar selectedDate = Calendar.getInstance();

                selectedDate.set(year,month,dayOfMonth);
                dateOfBirth = selectedDate.getTime();
                Toast.makeText(Add_Student.this, "Date selected: " + dateOfBirth.toString(),
                        Toast.LENGTH_SHORT).show();

            }
        } ,year,month,day ); datePickerDialog.show();

    }


    //Save Student Method

    private void saveStudentData(){

        String name = nameEditText.getText().toString();
        String department = departmentEditText.getText().toString();

        if (name.isEmpty() || department.isEmpty() || dateOfBirth == null || photo == null){
            Toast.makeText(this, "Please Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Student student = new Student(name, department, photo, dateOfBirth, 1);
        myViewModel.insertStudent(student);
        Toast.makeText(this, "Student saved Successfully", Toast.LENGTH_SHORT).show();
        finish();

    }



}