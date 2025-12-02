# Reactive Programming with Spring WebFlux

A reactive REST API built with Spring Boot WebFlux and MongoDB Atlas for non-blocking, asynchronous operations.
Also includes unit tests and tutorials for better understanding.
The home.html is also included for demo purposes.

## Tech Stack

- Java 21
- Spring Boot 3.3.5
- Spring WebFlux
- Spring Data MongoDB Reactive
- MongoDB Atlas
- Gradle

## Setup

### Database Configuration

Update `src/main/resources/application.properties`:
```properties
spring.application.name=ReactiveProgramming
spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/database-name?retryWrites=true&w=majority
```

## Run Application
```bash
.\gradlew.bat clean build
.\gradlew.bat bootRun
```

Application starts on `http://localhost:8080`

## API Endpoints

### Create Customer
```
POST /customer/create
Content-Type: application/json

{
  "name": "John Doe",
  "job": "Software Engineer"
}
```

### Find Customer
```
GET /customer/find-by-id?customerId={id}
```

### Create Order
```
POST /order/create
Content-Type: application/json

{
  "customerId": "customer-id",
  "total": 150.00,
  "discount": 15.00
}
```

### Sales Summary
```
GET /sales/summary
```

Returns total sales by customer name.

## Testing
```bash
.\gradlew.bat test
```

## Troubleshooting

If connection fails, verify MongoDB URI in application.properties and restart application.

## License

MIT License

Copyright (c) 2025 Ricardo Vega