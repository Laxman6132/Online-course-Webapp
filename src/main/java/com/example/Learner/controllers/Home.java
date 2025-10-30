package com.example.Learner.controllers;

import com.example.Learner.models.Course;
import com.example.Learner.models.User;
import com.example.Learner.repositories.UserRepo;
import com.example.Learner.services.CourseServices;
import com.example.Learner.services.SignInUserServices;
import com.example.Learner.services.UserCourseServices;
import com.example.Learner.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/home")
public class Home {
    @Autowired
    UserCourseServices userCourseServices;
    @Autowired
    CourseServices courseServices;
    @Autowired
    UserServices userServices;
    @Autowired
    UserRepo userRepo;
    @Autowired
    SignInUserServices signInUserServices;

    @GetMapping()
    public String courses(Model model){
        List<Course> course = courseServices.viewAll();
        model.addAttribute("courseList",course);
        return "home";
    }
    @GetMapping("/{id}")
    public String courseDetails(@PathVariable int id,Model model){
        Course course = courseServices.viewById(id);
        model.addAttribute("course",course);
        return "course-details";
    }

    @GetMapping("/payment/{id}")
    public String bought(@PathVariable int id,Model model){
        Course course = courseServices.viewById(id);
        model.addAttribute("course",course);
        return "payment";
    }
    @GetMapping("/profile")
    public String profile(Model model){
        User user = signInUserServices.signInUser();
        model.addAttribute("user",user);
        return "Account-page";
    }
    @GetMapping("/edit-profile")
    public String editUserProfile(Model model){
        User user = signInUserServices.signInUser();
        model.addAttribute("user",user);
        return "edit-user";
    }
    @PostMapping("/successful/{id}")
    public String bougth_success(@PathVariable int id,Model model){
        userCourseServices.updateCoursetoUser(id);
        Course course = courseServices.viewById(id);
        model.addAttribute("course",course);
        return "buy-success";
    }
    @GetMapping("/my-courses")
    public String listCourses(Model model){
        List<Course> list = userCourseServices.viewUserCourses();
        model.addAttribute("courses",list);
        return "my-courses";
    }
    @PostMapping("/update-profile")
    public String UpdateUserProfile(@ModelAttribute User user){
        User user1 = signInUserServices.signInUser();
        user1.setUsername(user.getUsername());
        user1.setEmail(user.getEmail());
        user1.setPhno(user.getPhno());
        userServices.save(user1);
        return "redirect:/home/profile";
    }
    @GetMapping("/delete")
    public String DeleteUserProfile(){
        User user = signInUserServices.signInUser();
        userServices.deleteById(user.getUser_id());
        return "redirect:/logout";
    }
    @GetMapping("/show-courses")
    public String showCourses(Model model){
        List<Course> courses = courseServices.viewAll();
        model.addAttribute("courseList",courses);
        return "course-view";
    }
    @PostMapping("/add-course")
    public String addCourse(@ModelAttribute Course course){
        courseServices.save(course);
        return "redirect:/home/show-courses";
    }
    @GetMapping("/edit-course/{id}")
    public String editCourse(@PathVariable int id, Model model){
        Course course = courseServices.viewById(id);
        model.addAttribute("course",course);
        return "edit-course";
    }
    @PostMapping("/update-course")
    public String updateCourses(@ModelAttribute Course course){
        courseServices.Update(course.getCourse_id(),course);
        return "redirect:/home/show-courses";
    }
    @GetMapping("/delete_course/{id}")
    public String deleteCourse(@PathVariable int id){
        courseServices.delete(id);
        return "redirect:/home/show-courses";
    }
}
