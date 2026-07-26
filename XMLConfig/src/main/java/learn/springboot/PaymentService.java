package learn.springboot;

public class PaymentService {
  private String type;
  private int rtryCount;
  public PaymentService(String type, int rtryCount){
    this.type=type;
    this.rtryCount=rtryCount;
    System.out.println("Payment Service Constructor called");
  }

  public void doPayment(){
      System.out.println("Payment done successfully");
  }
}
