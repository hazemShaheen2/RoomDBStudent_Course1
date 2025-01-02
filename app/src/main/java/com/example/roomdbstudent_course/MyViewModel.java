package com.example.roomdbstudent_course;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class MyViewModel extends AndroidViewModel {

    MyRepository repository;



    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);

    }

    void insertCourse(Course course){

            repository.insertCourse(course);

    }

    void deleteCourse(Course course){

            repository.deleteCourse(course);


    }


    void updateCourse(Course course){

            repository.updateCourse(course);


    }

    LiveData<List<Course>> getAllCourses(){
        return repository.getAllCourses();

    }

    LiveData<List<Course>> getAllCoursesById(int courseId){
        return repository.getAllCoursesById(courseId);
    }

    //Student methods


    void insertStudent(Student student){

            repository.insertStudent(student);


    }

    void deleteStudent(Student student){

            repository.deleteStudent(student);
    }

    void updateStudent(Student student){

            repository.updateStudent(student);


    }



    LiveData<List<Student>> getAllStudents(){
        return repository.getAllStudents();
    }



    LiveData<List<Student>> getAllStudentByCourse(int courseId){
        return repository.getAllStudentByCourse(courseId);
    }

    LiveData<Student> getStudentById(int studentId) {
        return repository.getStudentById(studentId);
    }

}
