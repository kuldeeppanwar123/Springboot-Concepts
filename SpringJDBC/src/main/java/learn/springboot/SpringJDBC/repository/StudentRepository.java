package learn.springboot.SpringJDBC.repository;


import learn.springboot.SpringJDBC.model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

  private JdbcTemplate jdbcTemplate;

//  private StudentRowMapper studentRowMapper = new StudentRowMapper();

  private RowMapper<Student>rowMapper = new BeanPropertyRowMapper<>(Student.class);

  public StudentRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public Student createStudent(Student student) {
    String sql = """
                 INSERT into students (name, age, email) 
                 VALUES (?, ?, ?)""";
   int rowsAffected = jdbcTemplate.update(sql, student.getName(), student.getAge(), student.getEmail());
    if (rowsAffected == 1) {
      return student;
    }
    return null;
  }

  public Student updateStudent(Long id, Student student) {
    String sql = """
                 UPDATE students SET name=?, age=?, email=? WHERE id=?""";
    int rowsAffected = jdbcTemplate.update(sql, student.getName(), student.getAge(), student.getEmail(), id);
    if (rowsAffected == 1) {
      return student;
    }
    return null;
  }

  public boolean deleteStudent(Long id) {
    String sql = """
                 DELETE FROM students WHERE id=?""";
    int rowsAffected = jdbcTemplate.update(sql, id);
    return rowsAffected == 1;
  }

  public List<Student> getStudents() {
    String sql = """
                 SELECT id, name, age, email FROM students""";
    List<Student> students = jdbcTemplate.query(sql, rowMapper);
    return students;
  }

  public Student getStudentById(Long id) {
    String sql = """
                 SELECT id, name, age, email FROM students WHERE id=?""";
    Student student = jdbcTemplate.queryForObject(sql, rowMapper, id);
    return student;
  }
}
