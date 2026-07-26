package com.example.StudentManagementApp;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController
{

    @Autowired
    @Qualifier(value = "StudentRepo")
    private StudentRepo repo;


    @Qualifier(value = "StudentService")
    @Autowired
    private StudentService service;

    @GetMapping(value = "/getStudents/all")
    public ResponseEntity<List<Student>> getStudents()
    {
        return ResponseEntity.ok(this.service.getAllStudent());
    }


    @RequestMapping(value = "/addStudent",  method = RequestMethod.POST)
    public ResponseEntity<Boolean> addStudent(@RequestBody Student student)
    {
        return ResponseEntity.ok(this.service.addStudent(student));
    }
}
