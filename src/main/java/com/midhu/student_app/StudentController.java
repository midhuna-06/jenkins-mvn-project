package com.midhu.student_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class StudentController {

    @Autowired
    StudentRepo studRepo;

    @RequestMapping("/getStudents")

    public List<Student> getStudents(){

        return studRepo.findAll();
    }

    @RequestMapping("/addStudent")

    public void addStudent(){
        Student s = new Student();
        s.setName("Miruna");
        s.setAge(23);

        studRepo.save(s);
    }
}
