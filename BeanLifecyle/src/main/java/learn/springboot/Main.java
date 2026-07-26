package learn.springboot;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

public class Main {
  public static void main(String[] args) {
    ConfigurableApplicationContext context = new org.springframework.context.annotation.AnnotationConfigApplicationContext(AppConfig.class);
    OrderService orderService = context.getBean(OrderService.class);
    orderService.processOrder();
    context.close();
  }
}