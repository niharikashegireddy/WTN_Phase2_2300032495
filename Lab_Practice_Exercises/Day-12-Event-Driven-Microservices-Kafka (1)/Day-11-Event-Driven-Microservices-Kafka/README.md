# Day 11 — Event-Driven Microservices with Apache Kafka

## Lab objective
Build an event-driven flow in which Student Service publishes student lifecycle events and Marks Service consumes them asynchronously. This lab includes Kafka infrastructure, topic creation, JSON event contracts, producer/consumer code, error handling, verification, and a Postman collection.

## Prerequisites
- Java 17+
- Maven 3.9+
- Docker Desktop / Docker Engine with Compose
- Day 8/9/10 concepts: Eureka, service boundaries, Gateway, Feign, and Resilience4J
- Ports available: 9092, 8081, 8083

## Architecture
`POST /api/students` → Student Service → Kafka topic `student-events` → Marks Service consumer → log/record event.

Kafka is the event transport. The producer does not call the consumer synchronously. The consumer group is `marks-service-group`.

## Run the lab
1. Start Kafka: `docker compose up -d`.
2. Check broker: `docker compose ps` and `docker compose logs kafka`.
3. In a terminal: `cd student-service && mvn spring-boot:run`.
4. In another terminal: `cd marks-service && mvn spring-boot:run`.
5. Create a student using the Postman request or curl below.
6. Watch the Marks Service terminal for the consumed event.

```bash
curl -X POST http://localhost:8081/api/students \
  -H "Content-Type: application/json" \
  -d '{"studentId":101,"studentName":"Asha Rao","department":"CSE","email":"asha@example.com","marks":86}'
```

Expected response: HTTP 201 with the created student. The Marks Service should log a `StudentCreatedEvent`.

## Kafka topic checks
```bash
docker exec -it day11-kafka kafka-topics --bootstrap-server localhost:9092 --list
docker exec -it day11-kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic student-events --from-beginning
```
The application also has a `NewTopic` bean that creates `student-events` on startup.

## Exercises / submission checklist
- [ ] Explain synchronous request/response vs asynchronous event-driven communication.
- [ ] Start Kafka and verify broker health.
- [ ] Create/verify `student-events` topic.
- [ ] Implement a Kafka producer in Student Service.
- [ ] Publish a JSON event after student creation.
- [ ] Implement a Kafka consumer in Marks Service.
- [ ] Configure a consumer group and JSON deserialization.
- [ ] Verify that the consumer receives the event without a direct HTTP call.
- [ ] Test a second student and observe a second event.
- [ ] Stop Marks Service, create a student, restart Marks Service, and observe retained event consumption.
- [ ] Explain topic, partition, offset, producer, consumer, and consumer group.
- [ ] Discuss duplicate delivery and why consumers should be idempotent.
- [ ] Record screenshots of broker/topic, API response, and consumer log.

## Important notes
The consumer deserializer is configured to use the matching `com.wtn.marks.StudentCreatedEvent` class in Marks Service; its nested `Student` record matches the producer JSON payload. This is a teaching baseline, not a production-ready event platform. The consumer logs events rather than persisting marks. For production, add schema evolution (Avro/Protobuf/JSON Schema), authentication/TLS, observability, retry topics or a dead-letter topic, idempotency keyed by eventId, and an outbox pattern to avoid a database-commit/publish dual-write gap.

If using a Kafka broker on another host, change `spring.kafka.bootstrap-servers` in both services. The Docker Compose setup uses a single-node KRaft broker for local learning.
