package com.example.roomdbstudent_course;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public class MyRepository {
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;
    private LiveData<List<Student>> allStudents;
    private LiveData<List<Course>> allCourses;
    private LiveData<List<Course>> allCoursesById;
    private LiveData<List<Student>> allStudentsByCourse;



    MyRepository(Application application) {
        MyDatabase db = MyDatabase.getDatabase(application);
        studentDAO = db.studentDAO();
        courseDAO = db.courseDAO();
    }


// Course methods
    void insertCourse(Course course){
        MyDatabase.databaseWriteExecutor.execute(() -> {
            courseDAO.insertCourse(course);

        });

    }

    void deleteCourse(Course course){
        MyDatabase.databaseWriteExecutor.execute(() -> {
            courseDAO.deleteCourse(course);

        });

    }


    void updateCourse(Course course){
        MyDatabase.databaseWriteExecutor.execute(() -> {
            courseDAO.updateCourse(course);

        });

    }

    LiveData<List<Course>> getAllCourses(){
        return courseDAO.getAllCourses();

    }

    LiveData<List<Course>> getAllCoursesById(int courseId){
        return courseDAO.getAllCoursesById(courseId);
    }

    //Student methods


    void insertStudent(Student student){
        MyDatabase.databaseWriteExecutor.execute(() -> {
            studentDAO.insertStudent(student);

        });

    }

    void deleteStudent(Student student){
        MyDatabase.databaseWriteExecutor.execute(() -> {
            studentDAO.deleteStudent(student);

        });

    }

    void updateStudent(Student student){
        MyDatabase.databaseWriteExecutor.execute(() -> {
            studentDAO.updateStudent(student);

        });

    }



    LiveData<List<Student>> getAllStudents(){
        return studentDAO.getAllStudents();
    }



    LiveData<List<Student>> getAllStudentByCourse(int courseId){
        return studentDAO.getAllStudentByCourse(courseId);
    }

    LiveData<Student> getStudentById(int studentId) {
        return studentDAO.getStudentById(studentId);
    }


}
