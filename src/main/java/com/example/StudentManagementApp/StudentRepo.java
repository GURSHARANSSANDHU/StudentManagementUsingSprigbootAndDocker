package com.example.StudentManagementApp;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

@Repository(value = "StudentRepo")
public interface StudentRepo extends JpaRepositoryImplementation<Student, Integer> {

}
