package learn.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication
public class Springbootcore2Application {

  public static void main(String[] args) {
    ApplicationContext context = SpringApplication.run(Springbootcore2Application.class, args);
//    PaymentGatway paymentGatway = context.getBean(PaymentGatway.class);
//    paymentGatway.setType("UPI");
//    paymentGatway.setRetryCount(5);
//    System.out.println(paymentGatway.getType());

  }

}