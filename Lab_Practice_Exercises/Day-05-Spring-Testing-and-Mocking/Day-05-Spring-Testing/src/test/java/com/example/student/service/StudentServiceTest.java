package com.example.student.service;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repository;
    @InjectMocks StudentService service;
    Student student;
    @BeforeEach void setup(){student=new Student(null,"Asha","CSE","asha@example.com",88);}
    @Test void createStudentSavesStudent(){
        when(repository.save(student)).thenReturn(new Student(1L,"Asha","CSE","asha@example.com",88));
        Student result=service.createStudent(student);
        assertEquals(1L,result.getStudentId()); verify(repository).save(student);
    }
    @Test void getStudentReturnsStudent(){
        when(repository.findById(1L)).thenReturn(Optional.of(new Student(1L,"Asha","CSE","asha@example.com",88)));
        assertEquals("Asha",service.getStudent(1L).getStudentName());
    }
    @Test void getStudentThrowsWhenMissing(){
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class,()->service.getStudent(9L));
    }
    @Test void deleteStudentDeletesExistingStudent(){
        when(repository.findById(1L)).thenReturn(Optional.of(student));
        service.deleteStudent(1L); verify(repository).deleteById(1L);
    }
}
