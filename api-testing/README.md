# API Testing

API testing projects of my QA portfolio.

## Restful Booker

API tests for a booking management API, written with REST Assured, TestNG and Cucumber.

```
restful-booker/
├── docs/           # Test scenarios and test cases (Excel)
├── src/test/
│   ├── java/       # base, models, utils, tests, hooks, steps, runners
│   └── resources/  # config.properties, JSON schemas, Cucumber features
├── pom.xml
└── testng.xml
```

### Running the tests

```
cd api-testing/restful-booker
mvn clean test
```

### Main bugs found

- Creating a booking with an empty body or a missing field returns 500
- Invalid values are accepted (text as price becomes null, negative price)
- Patching only the check-in date corrupts the check-out date
- Date filters do not behave as documented

Some expected results rely on REST conventions where the documentation says nothing. Details are in `docs/`.
