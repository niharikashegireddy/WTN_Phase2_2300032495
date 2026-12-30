package com.wtn.student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.config.TopicBuilder;
@SpringBootApplication
public class StudentServiceApplication {
  public static void main(String[] args) { SpringApplication.run(StudentServiceApplication.class, args); }
  @Bean NewTopic studentEventsTopic() { return TopicBuilder.name("student-events").partitions(1).replicas(1).build(); }
}
