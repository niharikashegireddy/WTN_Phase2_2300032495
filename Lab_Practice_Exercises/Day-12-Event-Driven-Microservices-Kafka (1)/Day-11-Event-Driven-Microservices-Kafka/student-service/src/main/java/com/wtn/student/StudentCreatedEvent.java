package com.wtn.student;
import java.time.Instant;
import java.util.UUID;
public record StudentCreatedEvent(String eventId, String eventType, Instant occurredAt, Student student) {
  public static StudentCreatedEvent from(Student student) {
    return new StudentCreatedEvent(UUID.randomUUID().toString(), "STUDENT_CREATED", Instant.now(), student);
  }
}
