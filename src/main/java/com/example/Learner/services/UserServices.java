package com.example.Learner.services;

import com.example.Learner.models.Course;
import com.example.Learner.models.User;
import com.example.Learner.repositories.CourseRepo;
import com.example.Learner.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServices {
    @Autowired
    UserRepo userRepo;
    @Autowired
    CourseRepo courseRepo;
    public List<User> viewAll(){
        return userRepo.findAll();
    }
    public User viewById(int id){
        return userRepo.findById(id).get();
    }
    public void save(User user){
        userRepo.save(user);
    }
    public void deleteById(int id){
        userRepo.deleteById(id);
    }
    public void deleteAll(){
        userRepo.deleteAll();
    }
    public void updateUser(int id, User user){
        User user1 = userRepo.findById(id).get();
        user1.setUsername(user.getUsername());
        user1.setEmail(user.getEmail());
        user1.setPhno(user.getPhno());
        user1.setPassword(user.getPassword());
        user1.setCourses(user.getCourses());
        userRepo.save(user1);
    }

}
