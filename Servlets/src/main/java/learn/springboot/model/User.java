package learn.springboot.model;

public class User {
  private String name;
  private String email;
  private Integer id;
  private String mobile;

  public User(String name, String email, Integer id, String mobile) {
    this.name = name;
    this.email = email;
    this.id = id;
    this.mobile = mobile;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getMobile() {
    return mobile;
  }

  public void setMobile(String mobile) {
    this.mobile = mobile;
  }
}
