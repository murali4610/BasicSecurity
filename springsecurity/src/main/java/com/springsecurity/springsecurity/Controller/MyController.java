package com.springsecurity.springsecurity.Controller;

import com.springsecurity.springsecurity.Entity.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class MyController {

    List<Student> students = new ArrayList<>(
            Arrays.asList(
                    new Student(1, "ramu", 3300.00),
                    new Student(2, "babu", 2200.00)
            )
    );
    @GetMapping("/students")
    public List<Student> findAll(){
        return students;
    }
    @GetMapping("/csrf")
    public CsrfToken getcsrftokent(HttpServletRequest request){

        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public Student inset(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
