package learn.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
  @Autowired
  private PaymentService paymentService;

//    public OrderService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder() {
      paymentService.pay();
      System.out.println("placed order");
    }

    public void getOrder() {
      System.out.println("get order");
    }
}
