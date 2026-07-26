package learn.sprinboot.crud.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import learn.sprinboot.crud.exception.DuplicateResourceException;
import learn.sprinboot.crud.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import learn.sprinboot.crud.dto.CreateStudentRequestDto;
import learn.sprinboot.crud.dto.CreateStudentResponseDto;
import learn.sprinboot.crud.dto.UpdateStudentRequestDto;
import learn.sprinboot.crud.dto.UpdateStudentResponseDto;
import learn.sprinboot.crud.entity.Student;
import learn.sprinboot.crud.repository.StudenRepository;

@Service
public class StudentService {

	private final StudenRepository studenRepository;

	public StudentService(StudenRepository studenRepository) {
		this.studenRepository = studenRepository;
	}

	public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentReqDto) {
		Student student = mapToEntity(studentReqDto);

		if (emailExists(student)) {
			throw new DuplicateResourceException("Email already exists: "+student.getEmail());
		}

		Student savedStudent = studenRepository.save(student);
		return mapToCreateDto(savedStudent);
	}

	public CreateStudentResponseDto getStudent(Integer id) {
		return studenRepository.findByIdAndDeletedIsFalse(id)
				.map(this::mapToCreateDto)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
	}

	public List<CreateStudentResponseDto> getAllStudent() {
		return studenRepository.findByDeletedIsFalse().stream()
				.map(this::mapToCreateDto)
				.toList();
	}

	public UpdateStudentResponseDto updateStudent(Integer id, UpdateStudentRequestDto studentReq) {
		Student existingStudent = studenRepository.findByIdAndDeletedIsFalse(id).orElseThrow(()->new ResourceNotFoundException("Student not found for id: "+id));

		existingStudent.setName(studentReq.getName());
		existingStudent.setRollNo(studentReq.getRollNo());
		existingStudent.setSubject(studentReq.getSubject());
		existingStudent.setAge(studentReq.getAge());
		existingStudent.setDeleted(false);
		existingStudent.setUpdatedAt(LocalDateTime.now());

		Student savedStudent = studenRepository.save(existingStudent);
		return mapToUpdateDto(savedStudent);
	}

	public boolean deleteStudent(Integer id) {
		Student studentToBeDeleted = studenRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Student not found for id: "+id));

		studenRepository.delete(studentToBeDeleted);
		return true;
	}

	public boolean deleteStudentSoftly(Integer id) {
		Student student = studenRepository.findByIdAndDeletedIsFalse(id).orElseThrow(()->new ResourceNotFoundException("Student not found for id: "+id));

		student.setDeleted(true);
		student.setUpdatedAt(LocalDateTime.now());
		studenRepository.save(student);
		return true;
	}

	private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
		Student student = new Student();

		student.setName(studentReqDto.getName());
		student.setAge(studentReqDto.getAge());
		student.setEmail(studentReqDto.getEmail());
		student.setRollNo(studentReqDto.getRollNo());
		student.setSubject(studentReqDto.getSubject());
		student.setCreatedAt(LocalDateTime.now());
		student.setUpdatedAt(LocalDateTime.now());
		student.setDeleted(false);

		return student;
	}

	private CreateStudentResponseDto mapToCreateDto(Student student) {
		CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

		responseDto.setId(student.getId());
		responseDto.setName(student.getName());
		responseDto.setAge(student.getAge());
		responseDto.setEmail(student.getEmail());
		responseDto.setRollNo(student.getRollNo());
		responseDto.setSubject(student.getSubject());
		responseDto.setMessage("Student saved successfully");
		responseDto.setCreatedAt(student.getCreatedAt());
		responseDto.setUpdatedAt(student.getUpdatedAt());

		return responseDto;
	}

	private UpdateStudentResponseDto mapToUpdateDto(Student student) {
		UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();

		responseDto.setId(student.getId());
		responseDto.setName(student.getName());
		responseDto.setAge(student.getAge());
		responseDto.setEmail(student.getEmail());
		responseDto.setRollNo(student.getRollNo());
		responseDto.setSubject(student.getSubject());
		responseDto.setMessage("Student updated successfully");
		responseDto.setUpdatedAt(student.getUpdatedAt());

		return responseDto;
	}

	private boolean emailExists(Student student) {
		return studenRepository.existsByEmail(student.getEmail());
	}
}
