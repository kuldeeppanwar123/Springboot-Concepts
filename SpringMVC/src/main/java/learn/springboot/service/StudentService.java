package learn.springboot.service;

import learn.springboot.entity.Student;
import learn.springboot.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
  private StudentRepository studentRepository;

  public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  public Student save(Student student) {
    return studentRepository.save(student);
  }

  public Student findById(Long id) {
    return studentRepository.findById(id);
  }

  public List<Student> findAll() {
    return studentRepository.findAll();
  }
}
