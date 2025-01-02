package com.example.roomdbstudent_course;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    Button insert, addImage;
    Bitmap bitmap;
    MyViewModel myViewModel;

    CardView cardAddStudent, cardAddCourse, cardShowStudents, cardShowCourse;

    ActivityResultLauncher<Intent> cameraActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        bitmap = (Bitmap) result.getData().getExtras().get("data");
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardAddStudent = findViewById(R.id.card_add_student);
        cardAddCourse = findViewById(R.id.card_add_course);
        cardShowStudents = findViewById(R.id.card_show_students);
        cardShowCourse = findViewById(R.id.card_show_course);

        cardAddStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Add_Student.class);
                startActivity(intent);
            }
        });

        cardAddCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Add_Course.class);
                startActivity(intent);
            }
        });

       cardShowStudents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Student_List.class);
                startActivity(intent);
            }
        });

       cardShowCourse.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent intent = new Intent(MainActivity.this, Course_List.class);
               startActivity(intent);
           }
       });









        // 1. تعيين الـ Layout أولاً
         // تأكد من أن هذا هو الـ Layout الصحيح



    /*    myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        // 3. تعيين الـ Click Listeners
        insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myViewModel.insertCourse(new Course("java", 25));
                myViewModel.insertCourse(new Course("phthon", 20));
                myViewModel.insertCourse(new Course("Android", 50));
            }
        });*/

       /* addImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraActivityResultLauncher.launch(intent);
            }
        });*/
    }
}