package com.example.Filters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
//@Order(2)

public class LoggingFilter implements Filter {
  @Override
  public void init(FilterConfig filterConfig) throws ServletException {
    Filter.super.init(filterConfig);
  }

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    System.out.println("Logging Filter");

    System.out.println("Request : "+httpRequest.getMethod()+" "+httpRequest.getRequestURI());

    chain.doFilter(request,response);

    System.out.println("Response : "+httpResponse.getStatus());
  }


  @Override
  public void destroy() {
    Filter.super.destroy();
  }
}
