package com.example.AOPImpl2.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
//  @Before("execution(public String com.example.AOPImpl2.service.StudentService.getStudent(String))")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }


//  @Before("execution(public com.example.AOPImpl2.dto.Student " +
//      "com.example.AOPImpl2.service.StudentService." +
//      "createStudent(com.example.AOPImpl2.dto.Student))")
//  public void loBeforeMethod2() {
//    System.out.println("Method two Intercepted");
//  }


//  @Before("execution(public * com.example.AOPImpl2.service.StudentService.*(*))")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }


//  @Before("execution(public * com.example.AOPImpl2.service..(..))")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }


//  @Before("execution(public * com.example.AOPImpl2..*(..))")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }


//  @Before("within(com.example.AOPImpl2.service.StudentService)")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }


//  @Before("@annotation(jdk.jfr.Timespan)")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }


//  @Around("@annotation(jdk.jfr.Timespan)")
//  public void evaluteTimeSpan(ProceedingJoinPoint pjp) throws Throwable {
//    long start = System.currentTimeMillis();
//    pjp.proceed();
//    long end = System.currentTimeMillis();
//    System.out.println("Time taken : " + (end - start));
//  }


//  @Before("bean(studentService) || bean(studentSubservice)")
//  public void logBeforeMethod() {
//    System.out.println("Method one Intercepted");
//  }


//  @Before("within(com.example.AOPImpl2.service..*) && execution(public * *(..))")
//  public void logBeforeMethod() {
//    System.out.println("Method one Intercepted");
//  }


//  @Pointcut("within(com.example.AOPImpl2.service..*) && execution(public * *(..))")
//  public void myPointCut() {}
//
//  @Before("myPointCut()")
//  public void logBeforeMethod() {
//    System.out.println("Before Method Intercepted");
//  }
//
//  @Around("myPointCut()")
//  public void evaluteTimeSpan(ProceedingJoinPoint pjp) throws Throwable {
//    long start = System.currentTimeMillis();
//    pjp.proceed();
//    long end = System.currentTimeMillis();
//    System.out.println("Time taken : " + (end - start));
//  }

//  --------------------------------------------------------------------------------------------

//  @Before("com.example.AOPImpl2.aspect.ApplicationPointcuts.publicServiceMethodPointcut()")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }

//  @Before("args(com.example.AOPImpl2.dto.Student) && within(com.example.AOPImpl2.service)")
//  public void logBeforeMethodWithArgs() {
//    System.out.println("Method with Student argument Intercepted");
//  }

//  @Before("within(com.example.AOPImpl2.service.StudentService)")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }

//  @Before("@within(org.springframework.stereotype.Service)")
//  public void logBeforeMethod() {
//    System.out.println("Method Intercepted");
//  }

  @Before("target(com.example.AOPImpl2.service.StudentService)")
  public void logBefore() {
    System.out.println("Method Intercepted");
  }
}
