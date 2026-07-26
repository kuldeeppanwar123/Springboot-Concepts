package learn.springboot.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component
//@Primary
public class CardPayment implements Payment{
  public void pay(){
    System.out.println("paying using card");
  }
}
