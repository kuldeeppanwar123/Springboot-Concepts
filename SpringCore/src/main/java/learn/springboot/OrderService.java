package learn.springboot;


import learn.springboot.payment.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
//  @Autowired
  Payment paymentService;

  @Autowired
  public OrderService( Payment paymentService) {
    this.paymentService = paymentService;
  }


//  @Autowired
//  public OrderService(@Qualifier("upiPayment") Payment paymentService) {
//    this.paymentService = paymentService;
//  }

//  @Autowired
//  public void setPaymentService(PaymentService paymentService) {
//    this.paymentService = paymentService;
//  }

  public void placeOrder(){
    System.out.println("place order");
    paymentService.pay();
  }
}