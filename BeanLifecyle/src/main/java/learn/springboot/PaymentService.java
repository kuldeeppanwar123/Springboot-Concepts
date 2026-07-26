package learn.springboot;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component("UserBean")
public class PaymentService implements BeanNameAware {

  public void processPayment(){
    System.out.println("Processing payment");
  }

  @Override
  public void setBeanName(String name) {

    System.out.println("Bean Name: "+name);
  }
}
