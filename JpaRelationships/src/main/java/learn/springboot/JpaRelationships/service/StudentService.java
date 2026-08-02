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
  public class StudentService {

      private final StudentRepository studentRepository;
      private final DepartmentRepository departmentRepository;


      @Transactional
      public void createStudent(Student student, Long deptId) {
        Department department = departmentRepository.find(deptId);
        departmentRepository.save(department);
        student.setDepartment(department);
        department.getStudents().add(student);
        studentRepository.save(student);
      }

      @Transactional
      public void createStudent(Student student, String deptName) {
          Department department = new Department();
          department.setName(deptName);
          departmentRepository.save(department);
          student.setDepartment(department);
          department.getStudents().add(student);
          studentRepository.save(student);
      }
  }