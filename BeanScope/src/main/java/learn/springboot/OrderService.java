package learn.springboot;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Component
@Scope("singleton")
public class OrderService {
  public OrderService() {
    System.out.println("Order Service Created");
  }

  public void PlaceOder() {
    System.out.println("Placing Order");
  }
}
