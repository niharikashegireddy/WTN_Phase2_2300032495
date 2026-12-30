package com.wtn.student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class StudentEventPublisher {
  private final KafkaTemplate<String, StudentCreatedEvent> kafkaTemplate;
  private final String topic;
  public StudentEventPublisher(KafkaTemplate<String, StudentCreatedEvent> kafkaTemplate,
      @Value("${app.kafka.student-topic}") String topic) {
    this.kafkaTemplate = kafkaTemplate; this.topic = topic;
  }
  public void publish(Student student) {
    StudentCreatedEvent event = StudentCreatedEvent.from(student);
    kafkaTemplate.send(topic, String.valueOf(student.studentId()), event)
      .whenComplete((result, error) -> {
        if (error != null) System.err.println("Kafka publish failed: " + error.getMessage());
        else System.out.println("Published event " + event.eventId() + " to " + result.getRecordMetadata());
      });
  }
}
