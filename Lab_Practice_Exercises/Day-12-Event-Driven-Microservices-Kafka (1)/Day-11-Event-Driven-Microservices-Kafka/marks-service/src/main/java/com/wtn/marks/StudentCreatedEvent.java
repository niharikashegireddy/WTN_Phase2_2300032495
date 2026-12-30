package com.wtn.marks;
import java.time.Instant;
public record StudentCreatedEvent(String eventId, String eventType, Instant occurredAt, Student student) {
  public record Student(Integer studentId, String studentName, String department, String email, int marks) {}
}
