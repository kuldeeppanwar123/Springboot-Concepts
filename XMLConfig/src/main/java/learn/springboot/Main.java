package learn.springboot;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
    ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");

//    get bean by type
//    OrderService orderService = context.getBean(OrderService.class);

//    get bean by name/id
//    OrderService orderService = (OrderService) context.getBean("orderService");

    OrderService orderService = context.getBean("orderService", OrderService.class);
    orderService.placeOrder();
    UserService userService = context.getBean(UserService.class);
    userService.dispay();
    context.close();
  }
}