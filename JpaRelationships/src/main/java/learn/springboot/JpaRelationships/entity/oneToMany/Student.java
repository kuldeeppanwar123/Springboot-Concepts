package learn.springboot.JpaRelationships.entity.oneToMany;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public void addDepartment(Department department){
        this.department = department;
        department.getStudents().add(this);
    }

    public void removeDepartment(){
        this.department.getStudents().remove(this);
        this.department = null;
    }
}
