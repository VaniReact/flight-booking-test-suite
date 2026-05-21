# ✈️ Flight Booking Test Suite

An end-to-end automation framework built with Java targeting the
[Restful-Booker API](https://restful-booker.herokuapp.com) and a live travel demo UI.

![Java](https://img.shields.io/badge/Java-17-orange?logo=java)
![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?logo=apachemaven)
![Selenium](https://img.shields.io/badge/Selenium-4-43B02A?logo=selenium)
![RestAssured](https://img.shields.io/badge/RestAssured-5-brightgreen)
![TestNG](https://img.shields.io/badge/TestNG-7-blue)
![Cucumber](https://img.shields.io/badge/Cucumber-7-23D96C?logo=cucumber)
![CI](https://github.com/YOUR_USERNAME/flight-booking-test-suite/actions/workflows/test.yml/badge.svg)

---

## Stack

| Layer | Tool |
|---|---|
| Language | Java 17 |
| Build | Maven |
| API Testing | RestAssured 5 + Hamcrest |
| UI Testing | Selenium WebDriver 4 |
| Test Runner | TestNG 7 |
| BDD | Cucumber 7 |
| Reporting | Allure 2 |
| CI/CD | GitHub Actions |

---

## Project Structure
src/
├── main/java/com/flightbooking/models/     # POJOs
└── test/java/com/flightbooking/
├── api/        # RestAssured tests
├── ui/         # Selenium Page Object Model
├── bdd/        # Cucumber step definitions
├── hybrid/     # API + UI combined tests
└── utils/      # ConfigReader, DriverFactory, Listeners

---

## Test Coverage

> 🚧 Coming soon

| Area | Status |
|---|---|
| API — CRUD operations | 🚧 In progress |
| API — Auth + Schema validation | 🚧 In progress |
| UI — End to end booking flow | ⏳ Planned |
| BDD — Gherkin feature scenarios | ⏳ Planned |
| Hybrid — API seeded UI tests | ⏳ Planned |
| CI — GitHub Actions pipeline | ⏳ Planned |

---

## How to Run

```bash
# Run all tests
mvn clean test

# Run smoke tests only
mvn clean test -Dgroups=smoke

# Generate Allure report
mvn allure:serve
```

---

## Author

**Your Name** — [github.com/XXXXXXXXXXXXX](https://github.com/XXXXXXXXXXXXX)