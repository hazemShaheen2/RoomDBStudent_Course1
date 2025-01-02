package com.example.roomdbstudent_course;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface StudentDAO {


    @Insert
    void insertStudent(Student student);

    @Delete
    void deleteStudent(Student student);

    @Update
    void updateStudent(Student student);


    @Query("select * from student")
    LiveData<List<Student>> getAllStudents();


    @Query("select * from student where courseId=:courseId")
    LiveData<List<Student>> getAllStudentByCourse(int courseId);

    @Query("select * from student where id=:id")
    LiveData<Student> getStudentById(int id);









}
