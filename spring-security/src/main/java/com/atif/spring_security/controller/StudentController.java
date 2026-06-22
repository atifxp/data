package com.atif.spring_security.controller;

import com.atif.spring_security.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    List<Student> students = new ArrayList<>(
            List.of(
                    new Student(1,"atif","mern"),
                    new Student(2,"azhar","java")
            )
    );

    @GetMapping("/students")
    public List<Student> getStudents(){
        return students;
    }
    @GetMapping("/csrf")
    public CsrfToken getCsrf(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");
    }
    @PostMapping("/students")
    public boolean addStudents(@RequestBody Student student){
        students.add(student);
        return true;
    }
}
