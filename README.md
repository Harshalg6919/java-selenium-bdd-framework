# Java Selenium REST Assured BDD Framework

A production-style hybrid test automation framework demonstrating **Java 17**, **Selenium 4**, **TestNG**, **Cucumber BDD**, and **REST Assured** working together. One framework handles both UI and API flows, using Page Object Model for UI and a clean client pattern for API.

**Test targets:**
- **UI:** [SauceDemo](https://www.saucedemo.com/) — public e-commerce demo site
- **API:** [Restful-Booker](https://restful-booker.herokuapp.com/) — public booking API designed for REST Assured practice

[![CI](https://github.com/Harshalg6919/java-selenium-bdd-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/Harshalg6919/java-selenium-bdd-framework/actions/workflows/ci.yml)

---

## Why This Stack

This framework mirrors the real-world shape of most enterprise SaaS QA teams:
- **Java + Selenium + TestNG** is the industry-standard automation stack
- **Cucumber BDD** makes tests readable to product managers and developers, not just SDETs
- **REST Assured** adds API testing without needing a second framework
- **Page Object Model** scales past 500+ scenarios without becoming a maintenance nightmare

The same framework handles both UI and API tests through shared hooks, shared scenario context, and tag-based runners.

---

## What's Demonstrated

- Thread-safe WebDriver via `ThreadLocal` for parallel UI execution
- Page Object Model with `PageFactory` and `@FindBy` annotations
- REST Assured fluent API with POJO serialization (Jackson)
- Shared `ScenarioContext` for passing data between steps (and between UI and API steps)
- Automated screenshot capture on UI test failures, attached to the Cucumber report
- Parallel scenario execution via TestNG `DataProvider(parallel = true)`
- Tag-based test selection: `@ui`, `@api`, `@smoke`, `@regression`
- Environment-driven config via `config.properties` (override with system properties)
- JSON schema validation for API response contracts
- GitHub Actions CI on every push/PR

---

## Project Structure

```
java-selenium-bdd-framework/
├── .github/workflows/ci.yml
├── pom.xml
├── testng.xml
├── src/
│   ├── main/java/com/harshalg/automation/
│   │   ├── api/
│   │   │   ├── clients/BookingClient.java
│   │   │   └── models/              # Booking, BookingDates, AuthRequest, AuthResponse
│   │   ├── ui/pages/                # BasePage + LoginPage, InventoryPage, CartPage, CheckoutPage
│   │   ├── driver/DriverFactory.java
│   │   ├── config/ConfigReader.java
│   │   └── context/ScenarioContext.java
│   └── test/
│       ├── java/com/harshalg/automation/
│       │   ├── hooks/Hooks.java
│       │   ├── runners/TestRunner.java
│       │   └── stepdefs/
│       │       ├── ui/              # LoginSteps, CartSteps, CheckoutSteps
│       │       └── api/             # AuthSteps, BookingSteps
│       └── resources/
│           ├── features/
│           │   ├── ui/              # login.feature, cart.feature, checkout.feature
│           │   └── api/             # auth.feature, booking_crud.feature
│           ├── config.properties
│           └── logback.xml
└── README.md
```

---

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+
- Chrome browser (Selenium Manager downloads the driver automatically)

### Install & Run

```bash
git clone https://github.com/Harshalg6919/java-selenium-bdd-framework.git
cd java-selenium-bdd-framework

# Run all tests (headless)
mvn clean test

# Run with browser visible
mvn clean test -Dheadless=false

# Run only UI tests
mvn clean test -Dcucumber.filter.tags="@ui"

# Run only API tests (no browser needed)
mvn clean test -Dcucumber.filter.tags="@api"

# Run only smoke tests across both layers
mvn clean test -Dcucumber.filter.tags="@smoke"
```

### View Reports
After a run, open `target/cucumber-reports.html` in your browser. Failure screenshots are attached inline to the failing scenario.

---

## Architecture Decisions

### Thread-Safe Driver via ThreadLocal
`DriverFactory` holds a `ThreadLocal<WebDriver>` so each TestNG thread gets its own browser instance. Enables safe parallel execution without tests stepping on each other's sessions.

### PageFactory + @FindBy
Page objects use Selenium's `PageFactory` pattern with `@FindBy` annotations. Classic, readable, and what most enterprise Java SDETs reach for first.

### Clean API Client Pattern
`BookingClient` wraps REST Assured calls and returns typed POJOs. Step definitions stay clean and free of REST Assured boilerplate — just call `bookingClient.createBooking(booking)` and get a typed response.

### Shared ScenarioContext
A `ScenarioContext` bean (Cucumber PicoContainer DI) is shared across step definitions within a single scenario. Enables cross-step data passing — e.g., storing a booking ID created via API and asserting on it in a follow-up UI step (hybrid testing pattern).

### Screenshot on Failure
The `@After` hook checks `Scenario.isFailed()` and captures a PNG screenshot (UI tests only), embedding it directly into the Cucumber HTML report via `scenario.attach(...)`.

### Parallel Execution
`TestRunner` overrides `scenarios()` with `@DataProvider(parallel = true)`. Combined with `thread-count="2"` in `testng.xml`, Cucumber scenarios run in parallel. Scale up by increasing `thread-count`.

---

## Roadmap

- [ ] Allure reports with step-level timing
- [ ] Docker-based cross-browser grid (Selenoid or Selenium Grid 4)
- [ ] Performance smoke tests via REST Assured response time assertions
- [ ] API contract tests using Pact
- [ ] Mobile testing extension via Appium

---

## About

Built by [Harshal Gangurde](https://linkedin.com/in/harshal-gangurde-b17120185) — SDET at Gainsight, 5+ years automating enterprise SaaS with this exact stack.

## License

MIT
