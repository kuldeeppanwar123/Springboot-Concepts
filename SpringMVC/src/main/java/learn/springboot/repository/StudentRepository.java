package learn.springboot.repository;

import learn.springboot.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository {
  public Map<Long, Student> students = new HashMap<>();

  public Student save(Student student) {
    students.put(student.getId(), student);
    return student;
  }

  public Student findById(Long id) {
    return students.get(id);
  }

  public List<Student> findAll() {
    return new ArrayList<>(students.values());
  }
}
