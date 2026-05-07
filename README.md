# ParaBank Selenium Java Framework

Selenium-TestNG automation framework for the ParaBank demo banking application.

## Stack

- Java 17
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- ExtentReports

## Project Structure

- `src/test/java/com/parabank/pages` - Page Object classes with locators and action methods
- `src/test/java/com/parabank/tests` - TestNG test classes
- `src/test/java/com/parabank/base` - Base test lifecycle
- `src/test/java/com/parabank/utils` - Config, driver, reporting, screenshot, and test data helpers
- `src/test/java/com/parabank/listeners` - TestNG listeners and retry analyzer
- `src/test/resources/config/config.properties` - Browser, URL, timeout, headless, and retry configuration
- `src/test/resources/testdata` - DataProvider-backed test data
- `testng.xml` - Complete suite configuration

## Run

Install Maven, then run:

```bash
mvn test
```

Reports are generated at `reports/ParaBank-Automation-Report.html`. Failure screenshots are saved under `screenshots/`.

## Configuration

Edit `src/test/resources/config/config.properties`:

```properties
browser=chrome
baseUrl=https://parabank.parasoft.com/parabank/index.htm
timeout=15
headless=false
retryCount=0
```

Supported browser values are `chrome`, `firefox`, and `edge`.
