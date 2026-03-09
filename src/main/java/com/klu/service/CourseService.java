package com.klu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.klu.model.Course;

@Service
public class CourseService {

    List<Course> courses=new ArrayList<>();

    public List<Course> getAllCourses(){
        return courses;
    }

    public Course addCourse(Course c){
        courses.add(c);
        return c;
    }

    public boolean deleteCourse(int id){
        return courses.removeIf(c->c.getCourseId()==id);
    }

}