package org.example.Services;

import org.example.Controllers.StudentController;
import org.example.Repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repository;


    @Autowired
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
//    public StudentService(StudentRepository repository) {
//        this.repository = repository;
//        System.out.print("Constructor with parameter  ");
//
//    }

//    public StudentService() {
//        this.repository=new StudentRepository();
//        System.out.print("Emptyyyy Consructor ");
//    }
//    @Autowired
//    public StudentService(StudentRepository repository,StudentController controller) {
//        this.name="roaa";
//        this.repository = repository;
//        this.controller=controller;
//        System.out.print("Constructor with name and repo  ");
//
//    }

}
