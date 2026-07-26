package com.example.AOPImpl2.service.subservice;

import jdk.jfr.Timespan;
import org.springframework.stereotype.Service;

@Service
public class StudentSubservice {

  @Timespan
  public String getStudentDetail(String name){
    System.out.println("Student Detail : " + name);
    return name;
  }
}
