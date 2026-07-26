package learn.sprinboot.crud.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import learn.sprinboot.crud.dto.CreateStudentRequestDto;
import learn.sprinboot.crud.dto.CreateStudentResponseDto;
import learn.sprinboot.crud.entity.Student;
import learn.sprinboot.crud.repository.StudenRepository;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudenRepository studenRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentShouldSaveAndReturnDto() {
        CreateStudentRequestDto requestDto = new CreateStudentRequestDto();
        requestDto.setName("Riya");
        requestDto.setAge(21);
        requestDto.setEmail("riya@example.com");
        requestDto.setRollNo(101);
        requestDto.setSubject("Math");

        Student savedStudent = new Student();
        savedStudent.setId(1);
        savedStudent.setName("Riya");
        savedStudent.setAge(21);
        savedStudent.setEmail("riya@example.com");
        savedStudent.setRollNo(101);
        savedStudent.setSubject("Math");
        savedStudent.setCreatedAt(LocalDateTime.now());
        savedStudent.setUpdatedAt(LocalDateTime.now());
        savedStudent.setDeleted(false);

        when(studenRepository.existsByEmail("riya@example.com")).thenReturn(false);
        when(studenRepository.save(org.mockito.ArgumentMatchers.any(Student.class))).thenReturn(savedStudent);

        CreateStudentResponseDto result = studentService.createStudent(requestDto);

        assertEquals("Riya", result.getName());
        assertEquals("Student saved successfully", result.getMessage());
        verify(studenRepository).save(org.mockito.ArgumentMatchers.any(Student.class));
    }

    @Test
    void getStudentShouldReturnNullWhenStudentIsMissing() {
        when(studenRepository.findByIdAndDeletedIsFalse(99)).thenReturn(Optional.empty());

        CreateStudentResponseDto result = studentService.getStudent(99);

        assertNull(result);
    }
}
