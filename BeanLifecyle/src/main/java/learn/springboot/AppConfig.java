package learn.springboot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

//  @Bean(initMethod = "start")
//  public CartService orderService2() {
//    return new CartService();
//  }

//  @Bean(destroyMethod = "stop")
//  public UserService userService() {
//    return new UserService();
//  }
}
