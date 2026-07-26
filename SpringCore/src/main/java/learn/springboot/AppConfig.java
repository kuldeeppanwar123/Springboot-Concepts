package learn.springboot;

import learn.springboot.payment.CardPayment;
import learn.springboot.payment.Payment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("learn.springboot")
public class AppConfig {

  @Bean
  public User createUser() {
    return new User("Kuldeep", 24);
  }


  @Bean
  public CartService createCart() {
    return new CartService();
  }

  @Bean
  public Payment createCartPayment() {
    return new CardPayment();
  }

  @Bean
  public Payment createUpiPayment() {
    return new CardPayment();
  }

  @Bean
//  @Primary
  public OrderService createOrder(@Qualifier("createUpiPayment") Payment payment) {
    return new OrderService(payment);
  }
}
