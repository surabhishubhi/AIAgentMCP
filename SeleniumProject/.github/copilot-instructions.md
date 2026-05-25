<!-- Use this file to provide workspace-specific custom instructions to Copilot. For more details, visit https://code.visualstudio.com/docs/copilot/copilot-customization#_use-a-githubcopilotinstructionsmd-file -->

# Selenium Java Project - Development Guidelines

## Project Overview
This is a Selenium WebDriver automation testing project using Java and Maven. It's designed for automated web browser testing with support for Chrome, Firefox, and Edge browsers.

## Technology Stack
- **Language**: Java 1.8+
- **Build Tool**: Maven 3.6.0+
- **Testing Framework**: JUnit 4
- **Selenium**: WebDriver 3.141.59
- **Logging**: SLF4J 1.7.36

## Project Structure
```
src/
├── main/java/com/selenium/tests/     # Main application code
└── test/java/com/selenium/tests/     # Test code
```

## Key Guidelines

### 1. Test Development
- Place all test classes in `src/test/java/com/selenium/tests/`
- Extend or follow the pattern of `SampleWebTest.java`
- Use JUnit annotations: `@Before`, `@Test`, `@After`
- Use WebDriverWait for explicit waits (not Thread.sleep)
- Always implement proper tearDown to close browser

### 2. WebDriver Setup
- Download WebDriver executable for your browser:
  - Chrome: https://chromedriver.chromium.org/
  - Firefox: https://github.com/mozilla/geckodriver/releases
  - Edge: https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/
- Set the system property in test setup: `System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");`
- Example setup:
  ```java
  System.setProperty("webdriver.chrome.driver", "C:/drivers/chromedriver.exe");
  driver = new ChromeDriver();
  ```

### 3. Best Practices
- Use Page Object Model (POM) pattern for complex tests
- Prefer explicit waits over implicit waits
- Use meaningful test names
- Keep test data separate from test code
- Add assertions with descriptive messages
- Log test progress for debugging

### 4. Maven Commands
- `mvn clean install` - Install dependencies
- `mvn test` - Run all tests
- `mvn test -Dtest=ClassName` - Run specific test class
- `mvn test -Dtest=ClassName#methodName` - Run specific test

### 5. Code Standards
- Follow Java naming conventions
- Use consistent indentation (4 spaces)
- Add JavaDoc comments for complex methods
- Organize imports properly
- Use try-catch for resource management

### 6. Dependencies Management
- Add new dependencies to `pom.xml`
- Update version properties for easier maintenance
- Run `mvn clean install` after updating dependencies

### 7. Troubleshooting
- Clear Maven cache: `mvn clean`
- Verify Java version compatibility
- Ensure WebDriver manager is properly initialized
- Check browser availability and versions

## Common Tasks

### Adding a New Test
1. Create new Java file in `src/test/java/com/selenium/tests/`
2. Follow naming convention: `*Test.java`
3. Use JUnit annotations for test methods
4. Implement proper setUp and tearDown methods

### Running Tests
1. Command line: `mvn test`
2. IDE: Right-click test class → Run Tests
3. Specific test: `mvn test -Dtest=TestClassName`

### Debugging Tests
1. Add System.out.println() statements
2. Use breakpoints in IDE
3. Check WebDriver logs
4. Verify element selectors using browser DevTools

## Resources
- Selenium Official: https://www.selenium.dev/
- WebDriverManager: https://github.com/bonigarcia/webdrivermanager
- JUnit: https://junit.org/
- TestNG: https://testng.org/
