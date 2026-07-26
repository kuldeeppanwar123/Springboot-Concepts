package com.example.Filters.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
    System.out.println("PreHandle called");

    System.out.println("Http Method: " + request.getMethod());
    System.out.println("Request URI: " + request.getRequestURI());
    System.out.println("Request Params: " + request.getQueryString());
    System.out.println("Client IP: " + request.getRemoteAddr());
    System.out.println("Token Header: " + request.getHeader("token"));
    System.out.println("Host: " + request.getRemoteHost());

    if(handler instanceof HandlerMethod handlerMethod) {
      String controllerName = handlerMethod.getBeanType().getName();
      String methodName = handlerMethod.getMethod().getName();
      System.out.println("Controller Name: "+ controllerName);
      System.out.println("Method Name: " + methodName);
    }
    return true;
  }

//  @Override
//  public  void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception{
//    System.out.println("postHandle called");
//  }

  @Override
  public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                               @Nullable Exception ex) throws Exception {
    System.out.println("afterCompletion called");
    System.out.println("response status : " + response.getStatus());
  }
}
