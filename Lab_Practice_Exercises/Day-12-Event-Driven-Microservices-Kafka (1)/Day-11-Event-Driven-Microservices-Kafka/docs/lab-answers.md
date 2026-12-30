# Key concepts — Day 11

- **Producer:** application that writes records to Kafka; here Student Service.
- **Consumer:** application that reads records; here Marks Service.
- **Topic:** named stream of records, here `student-events`.
- **Partition:** ordered log segment within a topic. This local lab uses one partition.
- **Offset:** position of a record within a partition; Kafka tracks consumer progress.
- **Consumer group:** cooperating consumers sharing topic partitions; this lab uses `marks-service-group`.
- **Asynchronous communication:** producer and consumer are decoupled in time; producer does not wait for consumer business logic to finish.
- **At-least-once considerations:** consumers can see a record again after a crash/rebalance; use stable event IDs and durable idempotency.
- **Ordering:** Kafka ordering is guaranteed within a partition. Using studentId as the record key keeps events for a student on the same partition when partitions are increased.
- **Delivery caveat:** this demo publishes after in-memory insertion and is not transactionally coupled to a database. A production system should consider the transactional outbox pattern.
