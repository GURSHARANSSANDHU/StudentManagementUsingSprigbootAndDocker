package com.example.StudentManagementApp;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table(name = "STUDENT_DETAILS")
@Entity
@NoArgsConstructor
@Builder
public class Student
{

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_details_seq")
    @SequenceGenerator(name = "student_details_seq")
    @Column(name = "ROLL_NO")
    private Integer id;

    @Column(name = "STUDENT_NAME")
    private String name;

    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
}
