package com.example.student.controller;
import com.example.student.model.Student;
import com.example.student.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @MockBean StudentService service;
    @Test void createStudentReturnsCreated() throws Exception {
        Student input=new Student(null,"Asha","CSE","asha@example.com",88);
        when(service.createStudent(any())).thenReturn(new Student(1L,"Asha","CSE","asha@example.com",88));
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(input)))
           .andExpect(status().isCreated()).andExpect(jsonPath("$.studentId").value(1));
    }
    @Test void getAllStudentsReturnsJsonArray() throws Exception {
        when(service.getAllStudents()).thenReturn(List.of(new Student(1L,"Asha","CSE","asha@example.com",88)));
        mvc.perform(get("/api/students")).andExpect(status().isOk()).andExpect(jsonPath("$[0].studentName").value("Asha"));
    }
}
