package learn.springboot.JpaRelationships.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import learn.springboot.JpaRelationships.entity.oneToMany.Department;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {
  @PersistenceContext
  private EntityManager entityManager;

  public void save(Department department) {
    entityManager.persist(department);
  }

  public Department find(Long id) {
    return entityManager.find(Department.class, id);
  }
}
