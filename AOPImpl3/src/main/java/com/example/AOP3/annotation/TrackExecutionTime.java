package com.example.AOP3.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TrackExecutionTime {
  long warnAfter() default 2000;
  String operation() default "";
}
