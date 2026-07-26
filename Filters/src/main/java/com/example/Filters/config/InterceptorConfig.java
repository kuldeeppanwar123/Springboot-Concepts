package com.example.Filters.config;

import com.example.Filters.Interceptor.AuthencationInterceptor;
import com.example.Filters.Interceptor.AuthorizationInterceptor;
import com.example.Filters.Interceptor.LoggingInterceptor;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig  implements WebMvcConfigurer {
  public LoggingInterceptor loggingInterceptor;
  public AuthencationInterceptor authencationInterceptor;
  public AuthorizationInterceptor authorizationInterceptor;

  public InterceptorConfig(LoggingInterceptor loggingInterceptor, AuthencationInterceptor authencationInterceptor, AuthorizationInterceptor authorizationInterceptor) {
    this.loggingInterceptor = loggingInterceptor;
    this.authencationInterceptor = authencationInterceptor;
    this.authorizationInterceptor = authorizationInterceptor;
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(loggingInterceptor)
        .addPathPatterns("/api/**")
        .excludePathPatterns("/admin/*")
        .order(3);

    registry.addInterceptor(authencationInterceptor).order(1);

    registry.addInterceptor(authorizationInterceptor).order(2);
  }
}
