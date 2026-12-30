package com.wtn.marks;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
@Component
public class StudentEventConsumer {
  private final Set<String> processedEventIds = ConcurrentHashMap.newKeySet();
  @KafkaListener(topics = "student-events", groupId = "marks-service-group")
  public void consume(StudentCreatedEvent event) {
    // In-memory demonstration of idempotency. Use a durable unique eventId constraint in production.
    if (!processedEventIds.add(event.eventId())) {
      System.out.println("Duplicate ignored: " + event.eventId()); return;
    }
    System.out.printf("Consumed %s | studentId=%d | name=%s | marks=%d%n",
      event.eventType(), event.student().studentId(), event.student().studentName(), event.student().marks());
  }
}
