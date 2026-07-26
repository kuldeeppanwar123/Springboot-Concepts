package com.example.profiles;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/demo")
public class DemoController {

  @Value("${app.welcome.message}")
  private String messaage;

  @Value("${app.welcome.code}")
  private String code;

  @Value("${app.welcome.users}")
  private List<String>users;

//  @GetMapping("/greet")
  @QueryM
  public ResponseEntity<String> greet(){
    System.out.println("Users: " + users);
    return ResponseEntity.ok(messaage);
  }
}
