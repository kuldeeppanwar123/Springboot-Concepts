package com.example.AOPImpl.aspect;

import com.example.AOPImpl.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

  @Before("execution(String com.example.AOPImpl.service.StudentService.createStudent())")
  public void logBeforeMethod(JoinPoint joinPoint) {
    Object args = joinPoint.getArgs();
    System.out.println("LoggingAspect: Before method execution");
  }

  @AfterReturning(
      value = "execution(com.example.AOPImpl.dto.Student " +
          "com.example.AOPImpl.service.StudentService." +
          "createStudent(com.example.AOPImpl.dto.Student))",
      returning = "result")
  public void logAfterMethod(Student result) {
    result.setName("Kuldeep");
    result.setAge(24);
    System.out.println("LoggingAspect: After method execution");
  }

  @AfterThrowing(value = "execution(* com.example.AOPImpl.service.StudentService.createStudent(..))", throwing = "ex")
  public void logAfterException(Throwable ex) {
    System.out.println("LoggingAspect: Exception occurred : "+ex.getMessage());
  }

  @After("value = execution(* com.example.AOPImpl.service.StudentService.createStudent(..))")
  public void logAfterMethod() {
    System.out.println("LoggingAspect: After method execution finally");
  }

  @Around("execution(* com.example.AOPImpl.service.StudentService.createStudent(..))")
  public Object logAroundMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
    long startTime = System.currentTimeMillis();
    Object result = proceedingJoinPoint.proceed();
    long endTime = System.currentTimeMillis();
    System.out.println("Time taken by method is : "+(endTime-startTime)+" ms");
    return result;
  }


  @Around("execution(* com.example.AOPImpl.service.StudentService.getStudent(..))")
  public Object logAroundMethod1(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
    Object[] args = proceedingJoinPoint.getArgs();
    String name = (String) args[0];
    String modifiedName = name.toUpperCase();
    Object[] modifiedArgs = {modifiedName};
    String res = (String) proceedingJoinPoint.proceed(modifiedArgs);
    System.out.println("res in aspect : " + res);
    return "RESPONSE";
  }
}
