package com.wtn.exceptionhandling;

import com.wtn.exceptionhandling.entity.Student;
import com.wtn.exceptionhandling.exception.*;
import com.wtn.exceptionhandling.service.StudentService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    private final StudentService service = new StudentService();

    @Test
    void shouldReturnExistingStudent() {
        assertEquals("Ananya", service.getStudentById(1L).getStudentName());
    }

    @Test
    void shouldThrowWhenStudentDoesNotExist() {
        assertThrows(StudentNotFoundException.class, () -> service.getStudentById(999L));
    }

    @Test
    void shouldRejectDuplicateEmail() {
        Student duplicate = new Student(null, "Another", "ananya@example.com", 70);
        assertThrows(DuplicateStudentException.class, () -> service.addStudent(duplicate));
    }

    @Test
    void shouldRejectMarksOutsideRange() {
        Student invalid = new Student(null, "Ravi", "ravi@example.com", 120);
        assertThrows(InvalidMarksException.class, () -> service.addStudent(invalid));
    }
}
