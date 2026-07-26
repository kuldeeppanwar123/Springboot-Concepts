package learn.springboot;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService implements ApplicationContextAware /*implements InitializingBean, BeanNameAware */{
  Map<Integer, String>mp;

  public CartService() {
    this.mp = new HashMap<>();
    System.out.println("Cart Service Created");
  }

//  public void start(){
//    System.out.println("Initializing Cart Service");
//    mp.put(1, "One");
//    mp.put(2, "Two");
//  }

  @PostConstruct
  public void start2(){
    System.out.println("Initializing Cart Service");
    mp.put(1, "One");
    mp.put(2, "Two");
  }
  public void addtoCart(){
    System.out.println("Adding to cart");
  }

  @Override
  public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
    System.out.println("Application Context: "+applicationContext);
  }

//  @Override
//  public void afterPropertiesSet() throws Exception {
//    System.out.println("Cart Service Initialized");
//    mp.put(1,"One");
//    mp.put(2, "Two");
//  }
//
//  @Override
//  public void setBeanName(String name) {
//    System.out.println("Bean Name: "+name);
//  }
}
