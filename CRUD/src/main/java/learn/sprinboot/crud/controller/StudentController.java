package learn.sprinboot.crud.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import learn.sprinboot.crud.dto.CreateStudentRequestDto;
import learn.sprinboot.crud.dto.CreateStudentResponseDto;
import learn.sprinboot.crud.dto.UpdateStudentRequestDto;
import learn.sprinboot.crud.dto.UpdateStudentResponseDto;
import learn.sprinboot.crud.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@PostMapping
	public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto student) {
		CreateStudentResponseDto savedStudent = studentService.createStudent(student);

		return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Integer id) {
		CreateStudentResponseDto studentResp = studentService.getStudent(id);

		return ResponseEntity.ok(studentResp);
	}

	@GetMapping
	public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent() {
		List<CreateStudentResponseDto> studentList = studentService.getAllStudent();
		return ResponseEntity.ok(studentList);
	}

	@PutMapping
	public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestParam Integer id,
			@RequestBody UpdateStudentRequestDto studentReq) {
		UpdateStudentResponseDto studentResp = studentService.updateStudent(id, studentReq);

		return ResponseEntity.ok(studentResp);
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteStudent(@RequestParam Integer id) {
		boolean isDeleted = studentService.deleteStudent(id);

		return ResponseEntity.noContent().build();
	}

	@PatchMapping("/delete-soft")
	public ResponseEntity<Void> deleteStudentSoftly(@RequestParam Integer id) {
		boolean isDeleted = studentService.deleteStudentSoftly(id);

		return ResponseEntity.noContent().build();
	}
}
