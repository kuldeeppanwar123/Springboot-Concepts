package learn.springboot.HibernateInternals.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import learn.springboot.HibernateInternals.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {
  @PersistenceContext
  private EntityManager entityManager;

  public void save(Student student) {
    entityManager.persist(student);
  }

  public void saveAll(List<Student> students) {
    int counter = 0;
    for (Student student : students) {
      entityManager.persist(student);

      if (++counter % 100 == 0) {
        entityManager.flush();
        entityManager.clear();
      }
    }
  }

  public Student findById(Long id) {
    Student s = entityManager.find(Student.class, id);
    return s;
  }

  public void remove(Student student) {
    entityManager.remove(student);
  }

  public void detach(Student student) {
    entityManager.detach(student);
  }
  public Student attachAgain(Student student) {
    return entityManager.merge(student);
  }

//  check if the object is in persistence context or not(managed state)
  public boolean checkObjectInPersistenceContext(Student student) {
    return entityManager.contains(student);
  }

  public void flush() {
    entityManager.flush();
  }

  public void refresh(Student student) {
    entityManager.refresh(student);
  }
}
