# Bean Validation Payment API

A comprehensive demonstration of Bean Validation in Spring Boot through a real-world Payment API.

## Features

- 6 production-grade custom validators (IBAN, Currency, Card Number, BIC, Amount, Refund)
- Nested object validation
- Cross-field validation
- Method-level validation
- RFC 7807 Problem Details error responses
- Comprehensive test suite

## Requirements

- Java 21
- Maven 3.x

## Running the Application

```bash
./mvnw spring-boot:run
```

Application will start on http://localhost:8080

## Testing

Run all tests:
```bash
./mvnw test
```

## API Endpoints

### Process Payment
```bash
POST /api/payments/process
```

### Refund Payment
```bash
POST /api/payments/refund
```

### Transfer Funds
```bash
POST /api/transfers
```

### Add Payment Method
```bash
POST /api/payment-methods
```

### Get Payment
```bash
GET /api/payments/{transactionId}
```

## Blog Post

See `blogdocs/bean-validation-guide.md` for the comprehensive guide to Bean Validation.

## Project Structure

- `validator/` - Custom validation annotations and implementations
- `dto/` - Request/response DTOs with validation
- `controller/` - REST controllers
- `service/` - Business logic (minimal for demo)
- `exception/` - Global exception handler

## License

MIT
