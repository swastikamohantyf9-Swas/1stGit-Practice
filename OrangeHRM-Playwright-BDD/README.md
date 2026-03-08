# Orange HRM Playwright BDD Cucumber Framework

A complete test automation framework for Orange HRM application using Playwright, TestNG, BDD, and Cucumber with Page Object Model design pattern.

## Project Structure

```
OrangeHRM-Playwright-BDD/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/orangehrm/
│   │           ├── pages/               # Page Object Classes
│   │           │   ├── LoginPage.java
│   │           │   ├── DashboardPage.java
│   │           │   ├── AdminPage.java
│   │           │   └── PIMPage.java
│   │           └── utils/               # Utility Classes
│   │               ├── DriverFactory.java
│   │               └── ConfigReader.java
│   └── test/
│       ├── java/
│       │   └── com/orangehrm/
│       │       ├── stepdefinitions/     # Cucumber Step Definitions
│       │       │   ├── LoginStepDefinitions.java
│       │       │   ├── AdminStepDefinitions.java
│       │       │   └── EmployeeStepDefinitions.java
│       │       └── runners/             # Test Runners
│       │           └── TestRunner.java
│       └── resources/
│           ├── features/                # Feature Files
│           │   ├── login.feature
│           │   ├── admin.feature
│           │   └── employee.feature
│           └── testng.xml              # TestNG Configuration
├── pom.xml                              # Maven Configuration
└── README.md                            # This file
```

## Test Cases Covered

### 1. Login Test Cases
- **Successful Login**: Validates user can login with valid credentials (Admin/admin123)
- **Failed Login**: Validates error message is displayed for invalid credentials

### 2. Admin Module Test
- **Admin Dashboard Access**: Validates admin can access admin module and view user management section

### 3. Employee Management Test
- **Employee List**: Validates user can navigate to PIM module and access employee list with search functionality

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Playwright (installed automatically via Maven)

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd OrangeHRM-Playwright-BDD
```

2. Install dependencies:
```bash
mvn clean install
```

3. Playwright browsers installation:
```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

## Configuration

Edit [src/main/java/com/orangehrm/utils/ConfigReader.java](src/main/java/com/orangehrm/utils/ConfigReader.java) to modify:

- **BASE_URL**: Application URL
- **VALID_USERNAME**: Login username (Default: Admin)
- **VALID_PASSWORD**: Login password (Default: admin123)
- **TIMEOUT**: Element wait timeout in milliseconds

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific feature:
```bash
mvn test -Dcucumber.filter.tags="@Smoke"
```

### Run with specific test runner:
```bash
mvn test -Dtest=TestRunner
```

## Test Report

After test execution, HTML report can be found at:
```
target/cucumber-report.html
```

## Key Features

✅ Page Object Model (POM) Design Pattern
✅ BDD with Cucumber & Gherkin Language
✅ Playwright for Browser Automation
✅ TestNG Integration
✅ Maven for Dependency Management
✅ Comprehensive Test Coverage
✅ Properties-based Configuration
✅ Detailed HTML Reports

## Technologies Used

- **Playwright**: 1.40.0
- **TestNG**: 7.8.1
- **Cucumber**: 7.14.0
- **Maven**: 3.6+
- **Java**: 11+

## Author Notes

- Tests are set to run in **headed mode** (visible browser window). To run in headless mode, modify [DriverFactory.java](src/main/java/com/orangehrm/utils/DriverFactory.java)
- All waits are configured with default timeouts for stability
- Use Chrome browser by default (can be changed in DriverFactory)

## Troubleshooting

### Playwright browsers not found:
```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

### Tests timing out:
- Increase TIMEOUT value in ConfigReader.java
- Check network connectivity to https://opensource-demo.orangehrmlive.com

## Future Enhancements

- Add parallel test execution
- Integration with CI/CD pipeline (Jenkins, GitHub Actions)
- Add screenshots and video recording on test failure
- Extend to cover more modules (Leave, Attendance, Report)
- Add performance metrics collection

---

**Happy Testing!** 🎯
