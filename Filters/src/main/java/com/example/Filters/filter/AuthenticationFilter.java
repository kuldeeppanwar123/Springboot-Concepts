package com.example.Filters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
//@Order(1)
public class AuthenticationFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    System.out.println("Authentication Filter");

    String token = httpRequest.getHeader("Authorization");
    String apiKey = httpRequest.getHeader("API-Key");
    if (token == null || !token.equals("12345")) {
      httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return;
    }

    if(apiKey == null || !apiKey.equals("abcde")){
      httpResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
      httpResponse.setContentType("application/json");
      httpResponse.getWriter().write("{\"error\": \"Invalid API Key\"}");
      return;
    }

    chain.doFilter(request,response);

  }
}
