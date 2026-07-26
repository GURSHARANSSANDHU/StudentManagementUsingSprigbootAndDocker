package com.example.StudentManagementApp;


import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.Future;

//BUSINESS LAYER................
@Service("StudentService")
public class StudentService
{

    @Qualifier(value = "StudentRepo")
    @Autowired
    private StudentRepo repo;


    public List<Student> getAllStudent()
    {
        return this.repo.findAll();
    }


    @Transactional
    public Boolean addStudent(Student student)
    {
        this.repo.save(student);
        return Boolean.TRUE;
    }


}
