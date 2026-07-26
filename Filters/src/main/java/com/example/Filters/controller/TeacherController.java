package com.example.Filters.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
  @PostMapping
  public ResponseEntity<String>create(){
    System.out.println("Controller called");
    return ResponseEntity.ok("Teacher created");
  }
}
