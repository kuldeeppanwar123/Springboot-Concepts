package learn.springboot.HibernateInternals.service;

import jakarta.transaction.Transactional;
import learn.springboot.HibernateInternals.model.Student;
import learn.springboot.HibernateInternals.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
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
        if(student==null){
            throw new RuntimeException("Student not found with id: " + id);
        }

        studentRepository.detach(student);
        Student student1 = studentRepository.attachAgain(student);

        student1.setName(reqStudent.getName());
        studentRepository.flush();
        student1.setAge(reqStudent.getAge());
        studentRepository.flush();
        student1.setEmail(reqStudent.getEmail());
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id);
        if (student != null) {
            studentRepository.remove(student);
        }
    }
}