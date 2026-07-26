package com.example.AOP3.service;

import com.example.AOP3.annotation.TrackExecutionTime;
import com.example.AOP3.dto.StudentDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String createStudent(StudentDto studentDto) {
        String message = "Creating student: name=" + studentDto.getName() +
                ", email=" + studentDto.getEmail() +
                ", age=" + studentDto.getAge();
        System.out.println(message);
        return message;
    }

    @TrackExecutionTime(warnAfter = 3000, operation = "Fetching student details")
    public String getStudent() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String message = "Fetching student details";
        System.out.println(message);
        return message;
    }
}
