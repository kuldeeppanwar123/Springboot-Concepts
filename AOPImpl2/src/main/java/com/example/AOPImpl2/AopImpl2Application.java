package com.example.AOPImpl2;

import com.example.AOPImpl2.service.StudentService;
import com.example.AOPImpl2.service.subservice.StudentSubservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AopImpl2Application implements ApplicationRunner {

	@Autowired StudentService studentService;
	@Autowired
	StudentSubservice studentSubservice;
	public static void main(String[] args) {
		SpringApplication.run(AopImpl2Application.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
//		studentService.getStudent("1");
//		studentService.getStudent2("1", 1);
//		studentSubservice.getStudentDetail("2");
		studentService.createStudent(null);
		studentService.createStudent2(null);
	}
}
