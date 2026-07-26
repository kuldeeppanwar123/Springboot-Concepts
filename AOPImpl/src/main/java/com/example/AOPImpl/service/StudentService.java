package com.example.AOPImpl.service;

import com.example.AOPImpl.dto.Student;
import org.springframework.boot.web.servlet.ServletRegistration;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
  public Student createStudent(Student student) {
    System.out.println("Creating student");
    return student;
//    throw new RuntimeException("Error occurred while creating student");
  }

  public String getStudent(String name) {
    System.out.println("Get student : " + name);
    return name;
  }
}
