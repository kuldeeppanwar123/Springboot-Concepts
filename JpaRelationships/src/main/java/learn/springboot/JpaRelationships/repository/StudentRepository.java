package learn.springboot.JpaRelationships.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import learn.springboot.JpaRelationships.entity.oneToMany.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
  @PersistenceContext
  private EntityManager entityManager;

  public void save(Student student) {
    entityManager.persist(student);
  }
}
