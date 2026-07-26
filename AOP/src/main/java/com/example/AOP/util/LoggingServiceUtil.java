package com.example.AOP.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class LoggingServiceUtil {
  public void logStart(String className, String methodName) {
    System.out.println("Log start :: " + className + " : " + methodName);
  }

  public void logEnd(String className, String methodName) {
    System.out.println("Log end :: " + className + " : " + methodName);
  }
}
