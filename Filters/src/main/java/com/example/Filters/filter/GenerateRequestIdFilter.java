package com.example.Filters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
//@Order(3)
public class GenerateRequestIdFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    String requestId = java.util.UUID.randomUUID().toString();
    httpRequest.setAttribute("requestId", requestId);
    System.out.println("Generate Request Id Filter");
    httpResponse.setHeader("X-Request-Id", requestId);

    chain.doFilter(request,response);

   httpResponse.setHeader("X-Request-Id", requestId);
  }
}
