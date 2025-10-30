package com.example.Learner.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int course_id;
    private String course_name;
    private String course_description;
    private String course_fees;
    private String duration;
    private String course_img;
    @ManyToMany(mappedBy = "courses")
    private List<User> users = new ArrayList<>();

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public int getCourse_id() {
        return course_id;
    }

    public void setCourse_id(int course_id) {
        this.course_id = course_id;
    }

    public String getCourse_name() {
        return course_name;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }

    public String getCourse_description() {
        return course_description;
    }

    public void setCourse_description(String course_description) {
        this.course_description = course_description;
    }

    public String getCourse_fees() {
        return course_fees;
    }

    public void setCourse_fees(String course_fees) {
        this.course_fees = course_fees;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getCourse_img() {
        return course_img;
    }

    public void setCourse_img(String course_img) {
        this.course_img = course_img;
    }


    public Course(int course_id, String course_name, String course_description, String course_fees, String duration, String course_img, List<User> users) {
        this.course_id = course_id;
        this.course_name = course_name;
        this.course_description = course_description;
        this.course_fees = course_fees;
        this.duration = duration;
        this.course_img = course_img;
        this.users = users;
    }

    public Course() {
    }

    @Override
    public String toString() {
        return "Course{" +
                "course_id=" + course_id +
                ", course_name='" + course_name + '\'' +
                ", course_description='" + course_description + '\'' +
                ", course_fees='" + course_fees + '\'' +
                ", duration='" + duration + '\'' +
                ", course_img='" + course_img + '\'' +
                ", users=" + users +
                '}';
    }
}
