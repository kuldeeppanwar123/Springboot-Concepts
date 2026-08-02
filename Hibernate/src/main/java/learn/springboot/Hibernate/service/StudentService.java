package learn.springboot.Hibernate.service;

import jakarta.transaction.Transactional;
import learn.springboot.Hibernate.model.Student;
import learn.springboot.Hibernate.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Student student) {
        studentRepository.save(student);
    }

    @Transactional
    public Student getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public void updateStudent(Long id, Student reqStudent) {
        Student student = studentRepository.findById(id);
        student.setName(reqStudent.getName());
        student.setAge(reqStudent.getAge());
        student.setEmail(reqStudent.getEmail());

    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id);
        if (student != null) {
            studentRepository.remove(student);
        }
    }
}
