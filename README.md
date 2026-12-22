# Capstone Project: Urban Ladder Test Automation

An automated UI test suite for [Urban Ladder](https://www.urbanladder.com/) built with Selenium WebDriver, Cucumber, TestNG, Maven, and Extent Reports.

## Test Coverage

- Home page sections
- Registration and login
- Product search
- Product details
- Shopping cart and checkout

The behavior scenarios are maintained as Gherkin `.feature` files under `Capstone_UrbanLadder/src/test/resources/features/`.

## Tech Stack

- Java 8
- Apache Maven
- Selenium WebDriver 4
- Cucumber
- TestNG
- Apache POI
- Extent Reports

## Prerequisites

- Java JDK 8 or later
- Apache Maven
- Google Chrome, Mozilla Firefox, or Microsoft Edge
- Internet access for the Urban Ladder website

Make sure `java` and `maven` are available on `PATH`.

## Setup

Clone the repository and enter the Maven project:

```bash
git clone https://github.com/siddartha1418/Capstone_project_UrbanLadder.git
cd Capstone_project_UrbanLadder/Capstone_UrbanLadder
```

Maven downloads the required dependencies automatically.

## Configuration

Edit `src/test/resources/config/config.properties` to change the target URL or browser:

```properties
URL = https://www.urbanladder.com/
Browser = chrome
```

Implemented browser values are `chrome` and `firefox`. The current `safari` case initializes `EdgeDriver`, so Edge should only be used with care until that configuration is corrected.

## Running the Tests

Run the complete TestNG suite from the Maven project directory:

```bash
mvn test
```

The suite configuration is:

- Test runner: `src/test/java/com/urbanladder/runners/RunnerUrbanLadderTestCase.java`
- TestNG suite: `src/test/java/com/urbanladder/runners/RunnerUrbanLaddertestng.xml`
- Cucumber scenarios: `src/test/resources/features/`

## Test Reports

After a run, generated reports and screenshots are available at:

- Cucumber HTML: `src/test/resources/Reports/cucumber-reports/CucumberTestReport.html`
- Cucumber JSON: `src/test/resources/Reports/cucumber-reports/CucumberTestReport.json`
- Extent Report: `src/test/resources/Reports/extent-reports/myExtentReport.html`
- Failure screenshots: `src/test/resources/Screenshots/`
- Maven/TestNG output: `test-output/`

## Project Structure

```text
Capstone_UrbanLadder/
├── pom.xml
├── src/test/java/com/urbanladder/
│   ├── pageClasses/
│   ├── runners/
│   ├── stepDefinition/
│   └── utility/
└── src/test/resources/
    ├── config/
    ├── features/
    ├── Reports/
    └── Screenshots/
```
