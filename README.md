# QA Portfolio

[![Tests API](https://github.com/fatima-Zahra-MAKROUM/qa-portfolio/actions/workflows/api-tests.yml/badge.svg)](https://github.com/fatima-Zahra-MAKROUM/qa-portfolio/actions/workflows/api-tests.yml)

QA testing portfolio: manual testing, UI automation with Selenium WebDriver, API automation with REST Assured and Cucumber, and test management with Jira and Xray.

## Repository structure

```
qa-portfolio/
├── orangehrm/
│   ├── manual-testing/        # Scenarios and test cases
│   └── automation-selenium/   # UI tests (Java, Selenium WebDriver, TestNG)
├── api-testing/
│   └── restful-booker/        # API tests (Java, REST Assured, TestNG, Cucumber)
├── docs/
│   └── xray/                  # Jira and Xray screenshots
├── .github/workflows/         # GitHub Actions pipeline
└── README.md
```

---

## OrangeHRM

Manual and automated tests on the [OrangeHRM public demo](https://opensource-demo.orangehrmlive.com).

### Scope

- 13 test scenarios: Authentication, PIM, Leave, Buzz
- 51 detailed test cases: Login (14) and PIM (37)
- 24 automated test cases
- Documentation: [scenarios, test cases and bug report](orangehrm/manual-testing/OrangeHRM_Test_Documentation.xlsx)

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

### Scope

- 67 documented test cases: Authentication (7), Booking (59), end-to-end flow (1)
- Manual results: 46 Passed, 21 Failed
- 28 automated test cases
- 35 tests in the default suite (30 TestNG, 5 Cucumber), plus 3 known-bug tests excluded from it
- Documentation: [scenarios, test cases and bug reports](api-testing/restful-booker/docs/Test_Cases_API_RestfulBooker.xlsx)

### Stack

Java 17, REST Assured, TestNG, Cucumber (Gherkin), JSON Schema Validator, Allure, Maven, GitHub Actions

### What the automation covers

- CRUD operations: create, read, full update (PUT), partial update (PATCH), delete
- Token and Basic authentication
- Negative tests (bad credentials, missing auth, invalid token, missing field, unknown id)
- JSON schema validation and an XML response check
- Serialization and deserialization with POJOs
- Reusable Request and Response Specifications
- Chained tests and parameterized tests (DataProvider)
- Gherkin scenarios with Cucumber (Scenario Outline, Background, Data Table, Doc String, tags)
- Externalized configuration (`config.properties`)

### Running the tests

Prerequisites: JDK 17, Maven.

```
cd api-testing/restful-booker
mvn test
```

### Allure report

```
cd api-testing/restful-booker
mvn clean test
mvn allure:serve
```

### Continuous integration

GitHub Actions runs the API tests on every push and pull request, and on demand.

- The API password is stored in a GitHub secret
- Allure results are uploaded as a downloadable artifact
- On demand, the results are also sent to Xray through its REST API

### Known limitations

The API is public and shared: data is reset regularly and response times may vary.

---

## Test management with Jira and Xray

Practice on a personal Jira Cloud site with the Xray app, using test cases from the two projects above.

### Manual tests: OrangeHRM

One sprint, from the user stories to the bug report:

- 3 user stories with acceptance criteria: add an employee, delete an employee, reset the password
- 7 manual tests with steps, reusable preconditions, and links to their user story
- 2 test plans and 3 test executions
- Results: 5 Passed, 2 Failed
- 1 bug created from a failed test and linked to both failed tests

The two failed tests cover the password reset: in this run, the demo answered "Reset password link was not sent" for a valid and for an unknown username.

![Xray test execution with passed and failed tests](docs/xray/xray-execution.png)

![Bug report in Jira](docs/xray/xray-bug.png)

### Automated tests: Restful Booker

When the GitHub Actions workflow is started manually, it sends the JUnit XML report to Xray. Xray creates the test execution, and the tests that do not exist yet: 35 results imported, 35 Passed.

![Automated results imported into Xray](docs/xray/xray-automation.png)

---

## Author

Fatima-Zahra Makroum
[GitHub](https://github.com/fatima-Zahra-MAKROUM)
