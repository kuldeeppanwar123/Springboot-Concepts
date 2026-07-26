package com.example.AOP3;

import com.example.AOP3.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Aop3Application implements CommandLineRunner {
  private StudentService studentService;

	public Aop3Application(StudentService studentService) {
		this.studentService = studentService;
	}
	public static void main(String[] args) {
		SpringApplication.run(Aop3Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		studentService.getStudent();
	}
}
