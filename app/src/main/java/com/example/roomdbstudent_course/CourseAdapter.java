package com.example.roomdbstudent_course;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
    private List<Course> courses;
    public CourseAdapter(List<Course> courses) {
        this.courses = courses;
    }



    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courses.get(position);
        holder.courseNameTextView.setText(course.getCourseName());
        holder.noOfStudentsTextView.setText("Students: " + course.getNoOfStudents());

    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    static class CourseViewHolder extends RecyclerView.ViewHolder {

        TextView courseNameTextView, noOfStudentsTextView;



        public CourseViewHolder(@NonNull View itemView) {

            super(itemView);
            courseNameTextView = itemView.findViewById(R.id.courseNameTextView);
            noOfStudentsTextView = itemView.findViewById(R.id.noOfStudentsTextView);
        }
    }

}
