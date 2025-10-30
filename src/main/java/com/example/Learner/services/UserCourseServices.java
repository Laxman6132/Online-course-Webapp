package com.example.Learner.services;

import com.example.Learner.models.Course;
import com.example.Learner.models.User;
import com.example.Learner.repositories.CourseRepo;
import com.example.Learner.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserCourseServices {
    @Autowired
    UserServices userServices;
    @Autowired
    UserRepo userRepo;
    @Autowired
    CourseRepo courseRepo;
    @Autowired
    SignInUserServices signInUserServices;
    public List<Course> viewUserCourses(){
        User user = signInUserServices.signInUser();
        List<Course> list = user.getCourses();
        return list;
    }
    public void updateCoursetoUser(int id){
        User user = signInUserServices.signInUser();
        Course course = courseRepo.findById(id).get();
        List<Course> list = user.getCourses();
        if(!list.contains(course)){
            list.add(course);
        }
        user.setCourses(list);
        userRepo.save(user);
    }
    public void deleteCourseinUserById(int id){
        Course course = courseRepo.findById(id).get();
        User user = signInUserServices.signInUser();
        List<Course> list = user.getCourses();
        if(list.contains(course)){
            list.remove(course);
        }
        user.setCourses(list);
        userServices.updateUser(user.getUser_id(),user);
    }
    public int userCourseLength(){
        User user = signInUserServices.signInUser();
        List<Course> list = user.getCourses();
        return list.size();
    }
}
