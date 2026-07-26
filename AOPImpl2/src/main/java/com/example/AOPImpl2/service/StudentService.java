package com.example.AOPImpl2.service;

import com.example.AOPImpl2.dto.Student;
import jdk.jfr.Timespan;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
  @Timespan
  public Student createStudent(Student student) {
    System.out.println("Creating student");
    return student;
  }

  public Student createStudent2(Student student) {
    System.out.println("Creating student");
    return (Student) student;
  }

  @Timespan
  public String getStudent(String name) {
    System.out.println("Get student : " + name);
    return name;
  }

  public String getStudent2(String name, int age) {
    System.out.println("Get student2");
    return name;
  }
}
