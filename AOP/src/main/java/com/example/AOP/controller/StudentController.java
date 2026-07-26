package com.example.AOP.controller;

import com.example.AOP.dto.Student;
import com.example.AOP.service.StudentService;
import com.example.AOP.service.StudentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
  private final StudentService studentService;
  @PostMapping
  public ResponseEntity<String>create(Student student) {
    studentService.create(student);
    return ResponseEntity.ok("DONE");
  }
}
