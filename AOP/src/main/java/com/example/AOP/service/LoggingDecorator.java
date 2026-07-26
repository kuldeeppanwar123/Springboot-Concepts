package com.example.AOP.service;

import com.example.AOP.dto.Student;
import com.example.AOP.util.LoggingServiceUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoggingDecorator  implements StudentService{
  private final StudentServiceImpl studentServiceImpl;
  @Override
  public void create(Student student) {
    LoggingServiceUtil.logStart("StudentServiceImpl", "createStudent");
    studentServiceImpl.create(student);
    LoggingServiceUtil.logEnd("StudentServiceImpl", "createStudent");
  }
}
