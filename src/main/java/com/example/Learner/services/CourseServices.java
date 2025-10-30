package com.example.Learner.services;

import com.example.Learner.models.Course;
import com.example.Learner.repositories.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServices {
    @Autowired
    CourseRepo courseRepo;
    public List<Course> viewAll(){
        return courseRepo.findAll();
    }
    public Course viewById(int id){
        return courseRepo.findById(id).get();
    }
    public void save(Course course){
        courseRepo.save(course);
    }
    public void delete(int id){
        courseRepo.deleteById(id);
    }
    public void deleteAll(){
        courseRepo.deleteAll();
    }
    public void Update(int id,Course course){
        Course course1 = courseRepo.findById(id).get();
        course1.setCourse_name(course.getCourse_name());
        course1.setCourse_fees(course.getCourse_fees());
        course1.setCourse_description(course.getCourse_description());
        course1.setDuration(course.getDuration());
        course1.setCourse_img(course.getCourse_img());
        course1.setUsers(course.getUsers());
        courseRepo.save(course1);
    }
}
