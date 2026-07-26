package learn.springboot;

public class UpiPayment implements Payment{
  @Override
  public void pay() {
    System.out.println("payment via UPI");
  }
}
