package learn.springboot;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner /*ApplicationRunner*/ {
  private PaymentGatway paymentGatway;

  public DemoRunner(PaymentGatway paymentGatway) {
    this.paymentGatway = paymentGatway;
  }

//  @Override
//  public void run(ApplicationArguments args) throws Exception {
//    paymentGatway.display();
//  }

  @Override
  public void run(String... args) throws Exception {
    paymentGatway.display();
  }
}
