package com.bci.firstapp.controller;

import com.bci.firstapp.model.Student;
import com.bci.firstapp.model.Lecturer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/course")
    public String course() {
        return "Enterprise Application Development";
    }

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(1, "Kamal Perera", "Enterprise Application Development");
    }

    @GetMapping("/university")
    public String university() {
        return "BCI Campus";
    }

    @GetMapping("/lecturer")
    public Lecturer getLecturer() {
        return new Lecturer(1, "Dr. Susara Thenuwara", "Computing", "susara@bci.lk");
    }

    @GetMapping("/greeting")
    public String greeting(@RequestParam(defaultValue = "Student") String name) {
        return "Hello, " + name + "! Welcome to Spring Boot.";
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam(defaultValue = "Student") String studentName) {
        return "Welcome, " + studentName + "!";
    }
}