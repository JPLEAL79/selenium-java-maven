# Selenium Java Maven Framework

A clean UI automation framework built with Java, Maven, Selenium WebDriver, TestNG, and Allure.

## Overview

This project follows a lightweight Page Object Model structure focused on readability, maintainability, and practical test automation. It avoids unnecessary complexity while keeping the codebase organized enough for team collaboration and future growth.

## Tech Stack

- Java 17
- Maven
- Selenium WebDriver 4.21.0
- TestNG
- Allure Reporting

## Project Structure

```text
selenium-java-maven/
|-- .gitignore
|-- pom.xml
|-- README.md
|-- suiteTest.xml
`-- src/
    `-- test/
        |-- java/
        |   |-- pages/
        |   |   |-- BasePage.java
        |   |   |-- FilterPage.java
        |   |   |-- HomePage.java
        |   |   |-- LoginPage.java
        |   |   `-- ShoppingCartPage.java
        |   |-- tests/
        |   |   |-- BaseTest.java
        |   |   |-- BrowserType.java
        |   |   |-- TestNGListeners.java
        |   |   `-- Tests.java
        |   `-- utils/
        |       |-- ConfigManager.java
        |       `-- ScreenshotUtils.java
        `-- resources/
            `-- config.example.properties
```

## Design Notes

- `pages/` contains the Page Objects used by the test flow.
- `tests/` contains the base test setup, listeners, browser selection, and test cases.
- `utils/` contains shared support classes such as configuration loading and screenshot handling.
- `resources/` contains local support files and configuration templates.

## Configuration

Create a local `config.properties` file under `src/test/resources/` when you need real credentials or environment-specific values.

Example:

```properties
emptyEmail=
emptyPassword=
email=your-email@example.com
password=your-password
```

If `config.properties` is not present, the framework falls back to `config.example.properties`.

## Running the Tests

Run the full suite with Maven:

```bash
mvn test
```

You can also run the suite directly from `suiteTest.xml` in your IDE.

## Allure Reporting

This framework integrates with Allure for test evidence and reporting.

- Raw Allure output is generated under `allure-results/`
- Screenshots on failure are attached through the TestNG listener
- Generated Allure artifacts should not be committed to the repository

Example:

```bash
allure serve allure-results
```

## Browser Management

The framework relies on Selenium Manager, so versioned driver binaries such as `chromedriver.exe` and `geckodriver.exe` are not required in the repository.

## Current Principles

- Keep the framework simple and readable
- Avoid duplicate setup logic
- Prefer clear abstractions over heavy architecture
- Keep generated artifacts out of source control
