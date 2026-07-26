package learn.sprinboot.crud.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import learn.sprinboot.crud.entity.Student;

public interface StudenRepository extends JpaRepository<Student, Integer> {
	Optional<Student> findByIdAndDeletedIsFalse(Integer id);

	List<Student> findByDeletedIsFalse();

	Boolean existsByEmail(String email);
}
