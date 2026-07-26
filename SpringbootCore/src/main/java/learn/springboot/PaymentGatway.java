package learn.springboot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatway {

  private PaymentProperties paymentProperties;

  public PaymentGatway(PaymentProperties paymentProperties) {
    this.paymentProperties = paymentProperties;
  }


  public String getType() {
    return paymentProperties.getType();
  }

  public int getRetryCount() {
    return paymentProperties.getRetryCount();
  }

  public boolean isEnabled() {
    return paymentProperties.isEnabled();
  }

  public int getTimeout() {
    return paymentProperties.getTimeout();
  }

  public void display() {
    System.out.println("Payment Type: " + getType());
    System.out.println("Retry Count: " + getRetryCount());
    System.out.println("Enabled: " + isEnabled());
    System.out.println("Timeout: " + getTimeout());
  }

//  @Value("${paymentGateway.type:UPII}")
//  private String type;
//
//  @Value("${paymentGateway.retryCount:3}")
//  private int retryCount;

//  public PaymentGatway(@Value("${paymentGateway.type}") String type, @Value("${paymentGateway.retryCount}") int retryCount) {
//    this.type = type;
//    this.retryCount = retryCount;
//  }

//  public void setType(String type) {
//    this.type = type;
//  }
//
//  public void setRetryCount(int retryCount) {
//    this.retryCount = retryCount;
//  }
//
//  public String getType() {
//    return type;
//  }
//
//  public int getRetryCount() {
//    return retryCount;
//  }
}
