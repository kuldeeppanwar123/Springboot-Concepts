package com.example.AOP.service;

import com.example.AOP.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {
  public void create(Student student) {
    System.out.println("Student saved");
  }
}
