package com.example.Learner.controllers;

import com.example.Learner.models.Course;
import com.example.Learner.repositories.CourseRepo;
import com.example.Learner.services.CourseServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiSave {
    @Autowired
    CourseServices courseServices;
    @GetMapping("/view")
    public List<Course> view(){
        return courseServices.viewAll();
    }
    @PostMapping("/store")
    public String store(@RequestBody Course course){
        courseServices.save(course);
        return "saved succesfully";
    }
}
