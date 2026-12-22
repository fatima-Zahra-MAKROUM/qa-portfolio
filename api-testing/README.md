# API Testing

API testing projects of my QA portfolio.

## Restful Booker

REST Assured automation of a booking management API.

```
restful-booker/
├── docs/           # Test scenarios and test cases (Excel)
├── src/test/
│   ├── java/       # base, models, utils, tests
│   └── resources/  # config.properties, JSON schemas
├── pom.xml
└── testng.xml
```

### Main bugs found

- Creating a booking with an empty body or a missing field returns 500
- Invalid values are accepted (text as price becomes null, negative price)
- Patching only the check-in date corrupts the check-out date
- Date filters do not behave as documented

Some expected results rely on REST conventions where the documentation says nothing. Details are in `docs/`.
