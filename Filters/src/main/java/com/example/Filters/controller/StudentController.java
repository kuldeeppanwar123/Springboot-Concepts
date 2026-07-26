package com.example.Filters.controller;

import com.example.Filters.dto.StudentDto;
import com.example.Filters.dto.StudentResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;
import org.springframework.web.servlet.function.ServerResponse;

@RestController
@RequestMapping("/api/students")
public class StudentController {

  @PostMapping
  public ResponseEntity<StudentResponse> createStudent(@RequestBody StudentDto studentDto, @RequestHeader("Authorization") String authorization, @RequestAttribute(value = "requestId", required = false) String requestId) {
    System.out.println("controller");
    System.out.println("Request ID: " + requestId);
    System.out.println("Authorization Token: " + authorization);

    HttpHeaders httpHeaders = new HttpHeaders();
    httpHeaders.add("name", "kuldeep");

    StudentResponse response = new StudentResponse();
    response.setMessage("Student created successfully");
    response.setName(studentDto.getName());
    return  ResponseEntity.ok(response);
  }
}
