package com.example.AOPImpl2.controller;

import com.example.AOPImpl2.dto.Student;
import com.example.AOPImpl2.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
  private final StudentService studentService;

  @PostMapping
  public ResponseEntity<Student> createStudent(@RequestBody Student student) {
    Student res = studentService.createStudent(student);
    return ResponseEntity.ok(res);
  }

  @GetMapping
  public ResponseEntity<String> getStudent() {
    String res = studentService.getStudent("kuldeep");
    return ResponseEntity.ok(res);
  }
}