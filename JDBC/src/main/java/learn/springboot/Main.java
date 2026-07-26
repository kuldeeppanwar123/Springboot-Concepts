package learn.springboot;

import learn.springboot.model.Student;
import learn.springboot.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
  public static void main(String[] args) {
    StudentRepository studentRepository = new StudentRepository();
    Student student = new Student();
//    student.setName("John Doe");
//    student.setAge(20);
//    student.setEmail("john.doe2@example.com");
//    studentRepository.createStudent(student);

    studentRepository.getStudentById(4);

    student.setName("Jane Doe updated");
    student.setAge(21);
    student.setEmail("jane.doe4@example.com");
    studentRepository.updateStudent(4, student);

    studentRepository.deleteStudent(4);

  }
}