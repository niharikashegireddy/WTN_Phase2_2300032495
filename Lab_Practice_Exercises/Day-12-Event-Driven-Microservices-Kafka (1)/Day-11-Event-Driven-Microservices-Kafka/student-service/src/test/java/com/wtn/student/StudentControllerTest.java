package com.wtn.student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(StudentController.class)
class StudentControllerTest {
  @Autowired MockMvc mvc;
  @MockBean StudentEventPublisher publisher;
  @Test void createReturns201AndPublishesEvent() throws Exception {
    mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON)
      .content("{\"studentId\":7,\"studentName\":\"Mira\",\"department\":\"CSE\",\"email\":\"mira@example.com\",\"marks\":91}"))
      .andExpect(status().isCreated());
    verify(publisher).publish(any(Student.class));
  }
}
