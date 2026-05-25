# Selenium Java Project

A comprehensive Selenium WebDriver automation testing project built with Java and Maven.

## Project Structure

```
SeleniumProject/
├── src/
│   ├── main/
│   │   └── java/com/selenium/tests/    # Main source code
│   └── test/
│       ├── java/com/selenium/tests/    # Test files
│       └── resources/                  # Test configuration files
├── pom.xml                             # Maven configuration
└── README.md                           # This file
```

## Prerequisites

- Java 8 or higher
- Maven 3.6.0 or higher
- Chrome/Firefox/Edge browser
- WebDriver executable matching your browser (download from https://chromedriver.chromium.org/)

## Setup Instructions

### 1. Clone or Extract the Project
```bash
cd SeleniumProject
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Run Tests
```bash
mvn test
```

## Features

- **Selenium WebDriver 3.141.59**: Stable version of Selenium for web automation
- **JUnit**: Testing framework for test organization and execution
- **SLF4J Logging**: Simple logging for debugging
- **Java 8 Compatible**: Works with Java 8 and higher

## Dependencies

| Dependency | Version | Purpose |
|-----------|---------|---------|
| Selenium Java | 3.141.59 | Web browser automation |
| JUnit | 4.13.2 | Unit testing framework |
| SLF4J | 1.7.36 | Logging framework |

## Creating Test Cases

### Example Test Class
Create a new test file in `src/test/java/com/selenium/tests/`:

```java
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class SampleTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver"

    @Test
    public void testPageTitle() {
        driver.get("https://www.example.com");
        assert driver.getTitle().contains("Example");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
```

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=SampleTest
```

### Run Specific Test Method
```bash
mvn test -Dtest=SampleTest#testPageTitle
```

## Build

To build the project:
```bash
mvn clean build
```

## Project Configuration

### Maven Compiler
- Source: Java 11
- Target: Java 11
- Encoding: UTF-8
.8
- Target: Java 1.8
- Maven Compiler Plugin: Compiles Java code
- Maven Surefire Plugin: Executes unit tests
- Maven Assembly Plugin: Creates executable JARs

## Troubleshooting

### Driver Not Found
If WebDriver is not found, ensure WebDriverManager is properly configured in your test setup.

### Test Execution Fails
1. Verify Java version: `java -version`
2. Verify Maven: `mvn -version`
3. Clear Maven cache: `mvn clean`

## Best Practices

- Use Page Object Model (POM) for better maintainability
- Implement explicit waits instead of hard waits
- Use meaningful test names and assertions
- Organize tests using TestNG or JUnit annotations
- Keep test data separate from test code

## Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager)
- [JUnit Documentation](https://junit.org/)
- [TestNG Documentation](https://testng.org/)

## License

This project is open source and available under the MIT License.
