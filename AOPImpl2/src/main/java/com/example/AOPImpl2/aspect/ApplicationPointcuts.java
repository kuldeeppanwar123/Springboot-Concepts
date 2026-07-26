package com.example.AOPImpl2.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class ApplicationPointcuts {
  @Pointcut("within(com.example.AOPImpl2.controller..*)")
  public void controllerPointcut() {}

  @Pointcut("within(com.example.AOPImpl2.service..*)")
  public void servicePointcut() {}

  @Pointcut("within(com.example.AOPImpl2.service.subservice..*)")
  public void subservicePointcut() {}

  @Pointcut("@annotation(org.springframework.web.bind.annotation.RequestMapping)")
  public void requestMappingPointcut() {}

  @Pointcut("@annotation(org.springframework.web.bind.annotation.GetMapping)")
  public void getMappingPointcut() {}

  @Pointcut("execution(public * *(..))")
  public void publicMethodPointcut(){}

  @Pointcut("servicePointcut() && publicMethodPointcut()")
  public void publicServiceMethodPointcut(){}

  @Pointcut("execution(* get*(..))")
  public void getterMethodPointcut() {}

  @Pointcut("@within(org.springframework.stereotype.Service)")
  public void serviceAnnotationPointcut(){}

  @Pointcut("@target(org.springframework.stereotype.Service)")
  public void serviceAnnotationTargetPointcut(){}

  @Pointcut("args(com.example.AOPImpl2.dto.Student)")
  public void studentArgumentPointcut() {}

  @Pointcut("bean(studentService)")
  public void studentServiceBeanPointcut() {}

  @Pointcut("bean(*Service)")
  public void anyServiceBeanPointcut() {}

  @Pointcut("@args(com.example.AOPImpl2.annotation.Loggable)")
  public void loggableAnnotationPointcut() {}

  @Pointcut("args(com.example.AOPImpl2.dto.Student) && within(com.example.AOPImpl2.service)")
  public void studentServiceMethodPointcut() {}
}
