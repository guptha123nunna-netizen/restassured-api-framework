# REST Assured API Automation Framework

A robust API test automation framework built with **Java + REST Assured**, designed for validating REST API endpoints covering KYC, Bonus, Deposit, and Payment service contracts.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 11+ |
| API Testing | REST Assured 5.x |
| Test Framework | TestNG |
| Build Tool | Maven |
| Reporting | ExtentReports |
| Serialisation | Jackson (JSON) |
| Logging | Log4j2 |

---

## Setup

```bash
git clone https://github.com/guptha123nunna-netizen/restassured-api-framework.git
cd restassured-api-framework
mvn clean test
```

---

## Key Features

- Request/Response specification reuse — no repeated header setup per test
- Schema validation — validates JSON structure not just values
- Data-driven API tests via TestNG DataProvider
- Negative test coverage — 4xx/5xx response validation
- Environment switching via Maven `-Denv=staging`
- Early defect detection — API tests run before UI tests in CI pipeline

---

## Author

**N Durga Guptha** — SDET, 2 years REST API test automation experience
