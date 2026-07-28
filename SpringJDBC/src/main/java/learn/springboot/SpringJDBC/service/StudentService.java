package learn.springboot.SpringJDBC.service;

import learn.springboot.SpringJDBC.model.Student;
import learn.springboot.SpringJDBC.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

  @Autowired
  private StudentRepository studentRepository;

  public Student createStudent(Student student) {
    return studentRepository.createStudent(student);
  }

  public Student updateStudent(Long id, Student student) {
    Student updated = studentRepository.updateStudent(id, student);
    if (updated == null) {
      throw new RuntimeException("Student with id " + id + " not found");
    }
    return updated;
  }

  public void deleteStudent(Long id) {
    boolean deleted = studentRepository.deleteStudent(id);
    if (!deleted) {
      throw new RuntimeException("Student with id " + id + " not found");
    }
  }

  public Student getStudentById(Long id) {
    Student student = studentRepository.getStudentById(id);
    if (student == null) {
      throw new RuntimeException("Student with id " + id + " not found");
    }
    return student;
  }

  public List<Student> getAllStudents() {
    return studentRepository.getStudents();
  }
}
