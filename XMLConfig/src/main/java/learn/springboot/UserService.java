package learn.springboot;

import java.util.List;

public class UserService {
  private String username;
  private List<String> roles;
  public UserService(String username, List<String> roles) {
    this.username = username;
    this.roles = roles;
    System.out.println("UserService bean is created");
  }

  public void dispay() {
    System.out.println("username is " + username);
    System.out.println("roles are " + roles);
  }

  public void initMethod() {
    System.out.println("this is init method of userservice");
  }

  public void cleanup() {
    System.out.println("this is destroy method of userservice");
  }
}
