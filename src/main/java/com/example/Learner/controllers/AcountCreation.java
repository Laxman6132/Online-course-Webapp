package com.example.Learner.controllers;

import com.example.Learner.models.User;
import com.example.Learner.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/signup")
public class AcountCreation {
    @Autowired
    UserServices userServices;
    @Autowired
    PasswordEncoder passwordEncoder;
    @GetMapping()
    public String account(Model model){
        model.addAttribute("user",new User());
        return "signup";
    }
    @PostMapping("/register")
    public String register(@ModelAttribute User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userServices.save(user);
        return "redirect:/login";
    }

}
