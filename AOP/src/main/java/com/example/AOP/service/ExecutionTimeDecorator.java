package com.example.AOP.service;

import com.example.AOP.dto.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Primary
public class ExecutionTimeDecorator implements StudentService{
  private final LoggingDecorator loggingDecorator;
  @Override
  public void create(Student student) {
    Long startTime=System.currentTimeMillis();
    loggingDecorator.create(student);
    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
    }
    System.out.println("Total execution time "+ (System.currentTimeMillis()-startTime));

  }
}
