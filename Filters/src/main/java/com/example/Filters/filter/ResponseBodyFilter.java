package com.example.Filters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

//@Component
public class ResponseBodyFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(httpResponse);
    chain.doFilter(request, responseWrapper);

    byte[]originalBodyBytes = responseWrapper.getContentAsByteArray();
    String responseBody = new String(originalBodyBytes);
    String modifiedBody = """
        {
           "originalResponse": %s,
           "message": "Response was modified by filter"
        }
        """.formatted(responseBody);
    responseWrapper.resetBuffer();
    responseWrapper.getWriter().write(modifiedBody);
    responseWrapper.copyBodyToResponse();
  }
}
