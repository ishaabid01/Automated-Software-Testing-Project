# Shopping Cart Automation Testing Project

## Project Overview
This project demonstrates automated testing of a Shopping Cart application using Java, Maven, Cucumber, and JUnit 5.

The project follows the Behavior-Driven Development (BDD) approach. Test scenarios are written in Gherkin language and executed using Cucumber.

## Technologies Used
- Java
- Maven
- Cucumber
- JUnit 5
- Gherkin

## Project Structure

```text
shopping-cart/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── shop/
│   │           └── Cart.java
│   └── test/
│       ├── java/
│       │   └── shop/
│       │       ├── RunCucumberTest.java
│       │       └── steps/
│       │           ├── CartSteps.java
│       │           ├── AdvancedCartSteps.java
│       │           ├── World.java
│       │           └── Hooks.java
│       └── resources/
│           ├── features/
│           │   └── cart.feature
│           └── junit-platform.properties
└── target/
    ├── cucumber-reports.html
    └── cucumber.json
```

## Features Tested
- Adding products to the shopping cart
- Adding multiple products
- Adding the same product more than once
- Removing products
- Calculating cart subtotal and total
- Applying SAVE10 and SAVE20 coupons
- Validating invalid coupons
- Checking shipping charges
- Rejecting invalid quantities
- Rejecting unknown products
- Testing products using Scenario Outline
- Testing multiple products using DataTable
- Custom parameter types
- Exception handling

## Running the Tests

Open Command Prompt in the project directory and run:

```bash
mvn clean test
```

Run Smoke tests:

```bash
mvn test "-Dcucumber.filter.tags=@smoke"
```

Run Regression tests:

```bash
mvn test "-Dcucumber.filter.tags=@regression"
```

Run Negative tests:

```bash
mvn test "-Dcucumber.filter.tags=@negative"
```

Exclude Negative tests:

```bash
mvn test "-Dcucumber.filter.tags=not @negative"
```

## Test Reports

After running the tests, reports are generated in the target directory:

- `target/cucumber-reports.html`
- `target/cucumber.json`

Open the HTML report in a web browser to view the test execution results.

## Author
CSE482 Automated Software Testing Project