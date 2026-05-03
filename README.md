# Customer Cucumber Demo

Spring Boot + Cucumber + RestAssured project to test a Customer REST API.

## Requirements
- Java 17+
- Maven 3.6+

## Project Structure
```
customer-cucumber-demo/
├── pom.xml
├── src/
│   ├── main/java/com/example/demo/
│   │   ├── DemoApplication.java       # Spring Boot main
│   │   ├── Customer.java              # Model
│   │   └── CustomerController.java    # REST API (CRUD)
│   ├── main/resources/
│   │   └── application.properties
│   └── test/
│       ├── java/com/example/demo/
│       │   ├── CucumberTestRunner.java        # JUnit5 runner
│       │   └── stepdefinitions/
│       │       ├── CucumberSpringConfig.java  # Spring context
│       │       └── CustomerSteps.java         # Step impls
│       └── resources/features/
│           └── customer.feature               # Test scenarios
```

## How to Run

### Step 1: Run the Spring Boot app (manual API check - optional)
```bash
mvn spring-boot:run
```
Then test in browser: http://localhost:8080/api/customers

### Step 2: Run Cucumber tests
```bash
mvn test
```

The test runner automatically starts Spring Boot on port 8080,
runs all feature scenarios, and stops the server.

### Step 3: View HTML report
Open: `target/cucumber-report.html`

## What's Tested
- GET all customers
- GET customer by ID (success + 404)
- POST create customer
- PUT update customer
- DELETE customer

## Adding Your Own Tests
1. Add scenarios in `customer.feature`
2. If a step doesn't exist, add it in `CustomerSteps.java`
3. Run `mvn test` again

## Common Issues
- **Port 8080 in use**: Change `server.port` in application.properties
- **Java version error**: Make sure JAVA_HOME points to Java 17+
- **Cucumber plugin in IntelliJ**: Install "Cucumber for Java" plugin for syntax highlighting
