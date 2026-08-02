package learn.springboot.Hibernate.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import learn.springboot.Hibernate.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {
  @PersistenceContext
  private EntityManager entityManager;

  public void save(Student student) {
    entityManager.persist(student);
  }

  public Student findById(Long id) {
    return entityManager.find(Student.class, id);
  }

  public void remove(Student student) {
      entityManager.remove(student);
  }

}
