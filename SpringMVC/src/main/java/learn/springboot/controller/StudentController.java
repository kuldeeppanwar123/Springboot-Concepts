package learn.springboot.controller;

import learn.springboot.entity.Student;
import learn.springboot.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
  private  StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @PostMapping
  public ResponseEntity<Student>create(@RequestBody Student student){
    return ResponseEntity.ok(studentService.save(student));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Student> getById(@PathVariable("id") Long id){
    Student student = studentService.findById(id);
    if(student == null){
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(student);
  }

  @GetMapping
  public ResponseEntity<List<Student>> getAll(){
    return ResponseEntity.ok(studentService.findAll());
  }
}
