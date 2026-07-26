package com.example.AOP3.aspect;

import com.example.AOP3.annotation.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SimpleAspect {
  @Around("@annotation(trackExecutionTime)")
  public Object monitor(ProceedingJoinPoint pjp, TrackExecutionTime trackExecutionTime) throws Throwable {
    long startTime = System.currentTimeMillis();
    Object output = pjp.proceed();
    long endTime = System.currentTimeMillis();
    if(endTime - startTime > trackExecutionTime.warnAfter()) {
      System.err.println("WARNING: " + trackExecutionTime.operation() + " took " + (endTime - startTime) + " milliseconds");
    }
    System.out.println(trackExecutionTime.operation() + " took " + (endTime - startTime) + " milliseconds");
    return output;
  }
}
