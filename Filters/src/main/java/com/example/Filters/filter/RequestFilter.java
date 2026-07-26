package com.example.Filters.filter;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;

//@Component
public class RequestFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

//   BufferedReader reader =   httpRequest.getReader();
//   StringBuilder body = new StringBuilder();
//   String line = reader.readLine();
//   while(line != null){
//     body.append(line);
//     line = reader.readLine();
//   }
   System.out.println("Request Body Filter");
   chain.doFilter(request, response);
  }
}
