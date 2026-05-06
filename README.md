# Spring Boot HackerRank Blank Practice

A fill-in-the-blanks Spring Boot REST API project designed to simulate a Western Union-style HackerRank assessment.
**Do not look at the solution.** Work through the TODOs from memory.

> NOTE: The project will NOT compile until you complete the TODOs. That is intentional.

---

## What This Project Is

A skeleton `Transaction` REST API using:
- Java 21 + Spring Boot 3.x
- Spring Web, Spring Data JPA, Validation
- H2 in-memory database
- JUnit 5 + MockMvc (disabled tests you must enable)

---

## Recommended Implementation Order

Work top-down: data layer → service → controller → error handling → tests.

1. `entity/Transaction.java` — Add JPA annotations and getters/setters first. Nothing works without this.
2. `entity/TransactionStatus.java` — Already complete. Just review it.
3. `dto/CreateTransactionRequest.java` — Add validation annotations and getters/setters.
4. `dto/UpdateStatusRequest.java` — Same pattern.
5. `dto/TransactionResponse.java` — Declare fields + implement `from(Transaction)`.
6. `dto/TransactionSummaryResponse.java` — Declare fields + constructor + getters.
7. `repository/TransactionRepository.java` — Extend `JpaRepository`, add derived query methods.
8. `service/TransactionService.java` — Declare all method signatures.
9. `service/TransactionServiceImpl.java` — Implement each method body. This is the hardest file.
10. `controller/TransactionController.java` — Wire up each endpoint. This is the most visible file.
11. `exception/GlobalExceptionHandler.java` — Add `@ExceptionHandler` methods for all exception types.
12. `controller/TransactionControllerTest.java` — Remove `@Disabled`, add imports, and fill in test bodies.

---

## Endpoints to Implement

| Method | URL                                      | Description                         | Response       |
|--------|------------------------------------------|-------------------------------------|----------------|
| POST   | `/api/transactions`                      | Create a transaction                | 201 Created    |
| GET    | `/api/transactions`                      | Get all (filter by status/currency) | 200 OK         |
| GET    | `/api/transactions/summary`              | Aggregate stats                     | 200 OK         |
| GET    | `/api/transactions/{id}`                 | Get by ID                           | 200 or 404     |
| GET    | `/api/transactions/reference/{ref}`      | Get by reference number             | 200 or 404     |
| PUT    | `/api/transactions/{id}/status`          | Update status                       | 200 OK         |
| DELETE | `/api/transactions/{id}`                 | Delete transaction                  | 204 No Content |

---

## How to Build and Run

```bash
# Build (skip tests until you have filled in the blanks)
./mvnw clean package -DskipTests

# Run the application
./mvnw spring-boot:run

# H2 console (browse while app is running)
http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:practicedb
# Username: sa
# Password: (leave blank)
```

---

## Curl Commands (use after you finish)

```bash
# Create a transaction
curl -s -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "referenceNumber": "TXN-001",
    "senderName": "Alice Smith",
    "receiverName": "Bob Jones",
    "amount": 250.00,
    "currency": "USD"
  }' | jq .

# Get all transactions
curl -s http://localhost:8080/api/transactions | jq .

# Get all transactions filtered by status
curl -s "http://localhost:8080/api/transactions?status=PENDING" | jq .

# Get all transactions filtered by currency
curl -s "http://localhost:8080/api/transactions?currency=USD" | jq .

# Get all transactions filtered by both status and currency
curl -s "http://localhost:8080/api/transactions?status=PENDING&currency=USD" | jq .

# Get transaction by ID
curl -s http://localhost:8080/api/transactions/1 | jq .

# Get transaction by reference number
curl -s http://localhost:8080/api/transactions/reference/TXN-001 | jq .

# Update status
curl -s -X PUT http://localhost:8080/api/transactions/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "COMPLETED"}' | jq .

# Get summary
curl -s http://localhost:8080/api/transactions/summary | jq .

# Delete transaction
curl -s -X DELETE http://localhost:8080/api/transactions/1 -o /dev/null -w "%{http_code}\n"

# Trigger a 404
curl -s http://localhost:8080/api/transactions/9999 | jq .

# Trigger a 409 duplicate
curl -s -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "referenceNumber": "TXN-001",
    "senderName": "Alice Smith",
    "receiverName": "Bob Jones",
    "amount": 250.00,
    "currency": "USD"
  }' | jq .

# Trigger a 400 validation error (blank senderName)
curl -s -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "referenceNumber": "TXN-002",
    "senderName": "",
    "receiverName": "Bob Jones",
    "amount": 250.00,
    "currency": "USD"
  }' | jq .
```

---

## How to Run Tests

```bash
# Run all tests (enable @Disabled tests first by removing the annotation)
./mvnw test

# Run only the controller test class
./mvnw test -Dtest=TransactionControllerTest

# Run a single test method
./mvnw test -Dtest=TransactionControllerTest#createTransaction_shouldReturn201_whenRequestIsValid
```

---

## Self-Grading Checklist

Work through each item manually with curl after you complete the implementation.

- [ ] Can I create a transaction and get back a 201 with a response body?
- [ ] Can I reject an invalid request body (blank field, missing amount) with a 400?
- [ ] Can I reject a duplicate referenceNumber with a 409?
- [ ] Can I get all transactions with a 200?
- [ ] Can I filter transactions by status?
- [ ] Can I filter transactions by currency?
- [ ] Can I filter transactions by both status and currency?
- [ ] Can I get a transaction by id with a 200?
- [ ] Can I get a 404 when looking up a missing id?
- [ ] Can I get a transaction by reference number?
- [ ] Can I update the status of a transaction?
- [ ] Can I delete a transaction and get back a 204 with no body?
- [ ] Can I get a 404 when deleting a missing transaction?
- [ ] Can I return the summary endpoint with totalCount, totalAmount, countByStatus, totalAmountByCurrency?
- [ ] Do all tests pass after removing @Disabled?
