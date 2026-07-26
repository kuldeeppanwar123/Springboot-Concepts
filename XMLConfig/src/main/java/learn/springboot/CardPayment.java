package learn.springboot;

public class CardPayment implements Payment{
  @Override
  public void pay() {
    System.out.println("payment via card");
  }
}
