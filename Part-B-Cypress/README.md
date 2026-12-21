# Cypress UI Testing Project

## Project Overview
This project contains automated UI testing using Cypress. The SauceDemo website (https://www.saucedemo.com) is used as the testing application.

## Task 1: UI Test Suite (Functional Testing)

Task 1 covers functional testing of the SauceDemo website.

### Test Cases

**Login Testing**
1. Login with valid username and password.
2. Login with incorrect password and verify the error message.
3. Login with empty fields and verify the validation message.

**Navigation Testing**
1. Navigate to the shopping cart and verify the page.
2. Visit the Products and Your Cart pages and verify their headings.

**Form Testing**
1. Fill in checkout information and verify the checkout overview page.

## Task 2: Assertions, Aliases and Custom Commands

Task 2 covers advanced Cypress testing features.

### Test Cases and Features
1. Verify that an element is visible using `should('be.visible')`.
2. Verify the heading text using `should('have.text')`.
3. Verify an element's attribute using `should('have.attr')`.
4. Perform a negative assertion using `should('not.exist')`.
5. Create and use an alias with `.as()` and `cy.get('@usernameField')`.
6. Create and use a custom `login()` command.

### Cypress Features Used
- `beforeEach()`
- `cy.visit()`
- `cy.get()`
- `cy.should()`
- Aliases
- Custom Commands

## Project Structure

```text
Cypress-UI-Testing/
│
├── cypress/
│   ├── e2e/
│   │   ├── login.cy.js
│   │   ├── navigation.cy.js
│   │   └── task2.cy.js
│   │
│   └── support/
│       ├── commands.js
│       └── e2e.js
│
├── cypress.config.js
├── package.json
├── package-lock.json
└── README.md
```

## Installation

Make sure Node.js and npm are installed.

Install project dependencies:

```bash
npm install
```

## How to Run Tests

Open Cypress Test Runner:

```bash
npx cypress open
```

Run all tests in headless mode:

```bash
npx cypress run
```

## Difficulty Faced and Solution

During Task 2, I found it difficult to understand how to use custom commands and aliases in Cypress. Initially, one of my attribute assertion tests failed because I used an incorrect expected attribute value. I solved this problem by checking the correct HTML attribute and updating the test code. I also created a custom login command in `commands.js` to reuse login steps in multiple tests. After making these changes, I successfully ran my Cypress tests.

## Conclusion

Both tasks provided practical experience in Cypress automation testing, functional testing, assertions, aliases, and reusable custom commands.