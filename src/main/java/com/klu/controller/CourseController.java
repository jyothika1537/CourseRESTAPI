package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Course;
import com.klu.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService service;

    @GetMapping
    public ResponseEntity<List<Course>> getCourses(){
        return ResponseEntity.ok(service.getAllCourses());
    }

    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course c){
        return ResponseEntity.status(201).body(service.addCourse(c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id){

        if(service.deleteCourse(id))
            return ResponseEntity.ok("Course Deleted");

        return ResponseEntity.status(404).body("Course Not Found");
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<String> search(@PathVariable String title){
        return ResponseEntity.ok("Searching course: "+title);
    }

}