package learn.springboot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

  @Bean
  public OrderService orderService() {
    return new OrderService();
  }

  @Bean
  public OrderService orderService1() {
    return new OrderService();
  }
}
