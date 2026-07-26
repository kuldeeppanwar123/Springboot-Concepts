package learn.springboot;

import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

@Component
public class UserService /*implements DisposableBean*/ {

  public UserService() {
    System.out.println("UserService Created");
  }

  @PreDestroy
  public void stop() {
    System.out.println("UserService Destroyed");
  }

//  public void stop() {
//    System.out.println("UserService stop");
//  }

//  @Override
//  public void destroy() throws Exception {
//    System.out.println("UserService Destroyed");
//  }
}
