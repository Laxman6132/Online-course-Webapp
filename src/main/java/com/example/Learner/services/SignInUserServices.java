package com.example.Learner.services;

import com.example.Learner.models.User;
import com.example.Learner.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class SignInUserServices {
    @Autowired
    UserServices userServices;
    @Autowired
    UserRepo userRepo;

    public User signInUser(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepo.findByUsername(username).orElseThrow();
        return user;
    }

}
