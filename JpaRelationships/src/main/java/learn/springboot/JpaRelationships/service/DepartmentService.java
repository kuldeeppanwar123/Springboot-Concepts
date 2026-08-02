package learn.springboot.JpaRelationships.service;

import jakarta.transaction.Transactional;
import learn.springboot.JpaRelationships.entity.oneToMany.Department;
import learn.springboot.JpaRelationships.entity.oneToMany.Student;
import learn.springboot.JpaRelationships.repository.DepartmentRepository;
import learn.springboot.JpaRelationships.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    public void createDepartment(Department department){
        department.setId(null);
        departmentRepository.save(department);
    }

    @Transactional
    public void createDepartment(Department department, String studentName) {
        Student student = new Student();
        student.setName(studentName);
        student.setDepartment(department);
        department.getStudents().add(student);
        studentRepository.save(student);
        departmentRepository.save(department);
    }
}
