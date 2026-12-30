# Exercise 3 — Generate and verify SQL

Run `schema.sql` first, then `queries.sql` in MySQL.

## Verification
- Query 3 should show three mark rows from the sample data.
- Query 4 should show averages for both students.
- Query 5 should include Asha (average 90) and exclude Ravi (average 76).
- Query 6 should show student counts by department.
- Query 7 changes Ravi's department to IT; run Query 6 again to verify.

## GenAI prompt
Given the following MySQL table definitions and sample data, generate SQL for the requested task. Explain joins, filters, grouping and constraints. Check for ambiguous requirements and state assumptions. Do not invent columns or tables. Provide a SELECT preview before suggesting UPDATE or DELETE statements.

## Student task
Ask GenAI to generate one JOIN query, one aggregate query and one UPDATE query. Verify each against the actual schema and data. Use a transaction and inspect affected rows before destructive changes.
