package com.example.roomdbstudent_course;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CourseDAO {

     @Insert
    void insertCourse(Course course);

     @Delete
    void deleteCourse(Course course);

     @Update
    void updateCourse(Course course);


    @Query("select * from course")
    LiveData<List<Course>> getAllCourses();



    @Query("select * from course where courseId=:courseId")
    LiveData<List<Course>> getAllCoursesById(int courseId);







}
