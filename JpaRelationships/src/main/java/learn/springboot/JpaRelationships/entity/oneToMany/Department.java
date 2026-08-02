package learn.springboot.JpaRelationships.entity.oneToMany;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departments")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;

  @OneToMany(mappedBy = "department")
  private List<Student> students = new ArrayList<>();

  public void addStudent(Student student){
    this.students.add(student);
    student.setDepartment(this);
  }

  public void removeStudent(Student student){
    this.students.remove(student);
    student.setDepartment(null);
  }
}
