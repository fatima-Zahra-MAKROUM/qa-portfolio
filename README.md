# QA Portfolio

QA testing portfolio: manual testing, UI automation with Selenium WebDriver, and API automation with REST Assured.

## Repository structure

```
qa-portfolio/
├── orangehrm/
│   ├── manual-testing/        # Scenarios and test cases
│   └── automation-selenium/   # UI tests (Java, Selenium WebDriver, TestNG)
├── api-testing/
│   └── restful-booker/        # API tests (Java, REST Assured, TestNG)
└── README.md
```

---

## OrangeHRM

Manual and automated tests on the [OrangeHRM public demo](https://opensource-demo.orangehrmlive.com).

### Scope

- 13 test scenarios: Authentication, PIM, Leave, Buzz
- 51 detailed test cases: Login (14) and PIM (37)
- 24 automated test cases

### Manual testing results

50 Passed, 1 Failed: TC-LOGIN-12 (password reset, HTTP 504 error).

### Stack

Java 17, Selenium WebDriver 4.42.0, TestNG 7.12.0, Maven, Page Object Model, Chrome

### What the automation covers

- Valid login, invalid login, and empty fields
- Employee search
- Adding an employee, required fields, photo upload
- Boundary values (username) and password rules (DataProvider)
- Deletion and cancellation through a modal window
- Automatic screenshot on failure

### Running the tests

Prerequisites: JDK 17, Maven, Google Chrome.

```
cd orangehrm/automation-selenium
mvn test
```

### Known limitations

The demo is public and shared: data changes and some results may vary.

---

## API Testing: Restful Booker

Test automation for the [Restful Booker](https://restful-booker.herokuapp.com) API (booking management), following exploratory testing with Postman.

### Stack

Java 17, REST Assured, TestNG, Maven

### What the automation covers

- CRUD operations: creating, reading, fully updating (PUT), partially updating (PATCH), and deleting (DELETE) a booking
- Token-based authentication, centralized in a utility class
- JSON serialization and deserialization with POJOs
- Reusable Request and Response Specifications
- Chained tests (creation, then reading, updating, and deleting with the returned id)
- Parameterized tests with DataProvider
- Verification of HTTP status codes and JSON response content

### Running the tests

Prerequisites: JDK 17, Maven.

```
cd api-testing/restful-booker
mvn test
```

### In progress

- Negative tests (invalid data, missing or invalid token)
- Externalized configuration (`config.properties`)
- JSON schema validation
- Allure reports and automated execution with GitHub Actions

### Known limitations

The Restful Booker API is public and shared: data is reset regularly and response times may vary.

---

## Author

Fatima-Zahra Makroum
[GitHub](https://github.com/fatima-Zahra-MAKROUM)
