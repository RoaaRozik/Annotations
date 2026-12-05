package org.example.Controllers;


import org.example.Services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(@Lazy StudentService studentService) {

        this.studentService = studentService;
    }

}
