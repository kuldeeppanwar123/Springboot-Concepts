package learn.springboot;

import org.springframework.stereotype.Component;

@Component
public class OrderService {

  private PaymentService paymentService;

  public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  public void processOrder(){
    paymentService.processPayment();
    System.out.println("Processing order");
  }
}
