# User Form QA Automation Framework

Production-style Java Selenium + Cucumber framework for testing the Spring Boot Thymeleaf `User-Form-API` web app.

## Tech Stack

- Java 17
- Selenium 4
- Cucumber BDD
- JUnit 4 Runner
- Page Object Model
- WebDriverManager
- GitHub Actions CI
- HTML, JSON, and JUnit XML reports
- Screenshot on failure
- Environment config support

## Project Structure

```text
user-form-qa-automation/
├── pom.xml
├── README.md
├── .github/workflows/qa-tests.yml
├── src/test/java/com/connectadeveloper/qa
│   ├── config/ConfigReader.java
│   ├── constants/FrameworkConstants.java
│   ├── driver/DriverFactory.java
│   ├── hooks/Hooks.java
│   ├── pages/BasePage.java
│   ├── pages/HomePage.java
│   ├── pages/AboutPage.java
│   ├── runner/RunCucumberTest.java
│   ├── stepdefinitions/NavigationSteps.java
│   ├── stepdefinitions/UserFormSteps.java
│   └── utils/ScreenshotUtil.java
└── src/test/resources
    ├── config/config.properties
    ├── features/user_form.feature
    └── logback-test.xml
```

## How to Run Locally

Start your Spring Boot app first:

```bash
cd User-Form-API
mvn spring-boot:run
```

Then run QA tests:

```bash
cd user-form-qa-automation
mvn clean test
```

Run in Chrome headless mode:

```bash
mvn clean test -Dheadless=true
```

Run with specific app URL:

```bash
mvn clean test -DbaseUrl=http://localhost:8080
```

Run only smoke tests:

```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

Run regression tests:

```bash
mvn clean test -Dcucumber.filter.tags="@regression"
```

## Reports

After execution:

```text
target/cucumber-reports/cucumber-html-report.html
target/cucumber-reports/cucumber.json
target/cucumber-reports/cucumber.xml
```

Failed screenshots are stored here:

```text
target/screenshots/
```

## How CI Tests Developer Code

When a developer pushes code:

```text
Developer pushes code
  ↓
GitHub Actions builds Spring Boot app
  ↓
App starts on localhost:8080
  ↓
QA framework runs Selenium Cucumber tests
  ↓
Reports are uploaded
  ↓
Build passes or fails
```

## Branch Mapping Example

```text
app main branch      -> QA main branch
app develop branch   -> QA develop branch
app release branch   -> QA regression branch
feature branch       -> smoke tests only
```

In GitHub Actions, the QA branch is controlled by:

```yaml
ref: main
```

or:

```yaml
ref: qa-regression
```
