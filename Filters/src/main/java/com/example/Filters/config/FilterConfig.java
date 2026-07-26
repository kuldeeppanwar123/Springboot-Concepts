package com.example.Filters.config;

import com.example.Filters.filter.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {
//  @Bean
  public FilterRegistrationBean<DummyFilter> getDummyFilterBean(){
    FilterRegistrationBean<DummyFilter> registrationBean = new FilterRegistrationBean<>();
    registrationBean.setFilter(new DummyFilter());
    registrationBean.setOrder(1);
    registrationBean.addUrlPatterns("/api/*");
    registrationBean.setName("Dummy Filter");
    return registrationBean;
  }
}
