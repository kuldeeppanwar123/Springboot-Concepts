package learn.springboot.person;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Man implements Person {
  private String name;
  private String city;
  private String country;

  @Override
  public void introduce(String name) {
    System.out.println("Hello, my name is " + name);
  }

  @Override
  public void location(String city, String country) {
    System.out.println("I live in " + city + ", " + country);
  }
}
