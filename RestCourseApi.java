package com.example.rassul.controller;

import com.example.rassul.entity.Course;
import com.example.rassuul.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/courseApi/requests")
public class RestCoursesApi {
    private final CourseService service;

    @GetMapping
    public ResponseEntity<?> getAllCourses(){
        return new ResponseEntity<>(service.getAllCourse(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable String id){
        return new ResponseEntity<>(service.getCourseById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Course courses){
        return new ResponseEntity<>(service.saveCourse(courses), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id){
        service.deleteCourse(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}