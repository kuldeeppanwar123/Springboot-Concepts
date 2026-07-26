package learn.springboot.payment;

import org.springframework.stereotype.Component;

//@Component
public class UpiPayment implements Payment{
  public void pay(){
    System.out.println("paying using upi");
  }
}
