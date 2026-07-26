package com.example.Filters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
//@Order(4)
public class PerformanceFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    long startTime = System.currentTimeMillis();
    System.out.println("Performance Filter - Request Started");

    chain.doFilter(request, response);

    long endTime = System.currentTimeMillis();
    long totalTime = endTime - startTime;

    System.out.println("Performance Filter - Request Completed");
    System.out.println("Total Request Processing Time: " + totalTime + " ms");

    // Add the total time to response header
    httpResponse.setHeader("X-Process-Time", totalTime + " ms");

    // Optionally add the metric to the request for other components to access
    httpRequest.setAttribute("requestProcessingTime", totalTime);
  }
}

