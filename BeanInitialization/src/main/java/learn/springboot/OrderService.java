package learn.springboot;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class OrderService {
  private PaymentService paymentService;
  public OrderService(@Lazy PaymentService paymentService) {
    this.paymentService = paymentService;
    System.out.println("Order Service Initialized");
  }

  public void processOrder(){
    System.out.println("Processing order");
    paymentService.pay();
  }
}
