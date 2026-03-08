# Batch Scripts Guide - Orange HRM Playwright BDD Framework

This document explains how to use the batch scripts provided with the Orange HRM Playwright BDD Framework.

## Prerequisites

- Java 11+ (OpenJDK installed)
- Maven 3.6+ (installed)
- Windows OS (for batch script execution)

## Available Batch Scripts

### 1. **run-tests.bat** - Complete Test Execution
**Purpose**: Clean build, compile, and run all tests with full Extent and Cucumber reports

**How to use**:
```cmd
Double-click: run-tests.bat
OR
Command line: run-tests.bat
```

**What it does**:
- ✅ Verifies Java installation
- ✅ Verifies Maven installation
- ✅ Cleans previous build artifacts
- ✅ Installs all dependencies
- ✅ Compiles source code
- ✅ Runs all test suites
- ✅ Generates Cucumber Report
- ✅ Generates Extent Report
- ✅ Opens Extent Report automatically

**Best for**: Initial test runs and continuous integration

---

### 2. **run-tests-quick.bat** - Fast Test Execution
**Purpose**: Run tests quickly without cleaning (for development/reruns)

**How to use**:
```cmd
Double-click: run-tests-quick.bat
OR
Command line: run-tests-quick.bat
```

**What it does**:
- ✅ Runs tests directly (no clean)
- ✅ Faster execution
- ✅ Generates reports

**Best for**: Repeated test runs during development

---

### 3. **build-project.bat** - Project Build Only
**Purpose**: Compile the project without running tests

**How to use**:
```cmd
Double-click: build-project.bat
OR
Command line: build-project.bat
```

**What it does**:
- ✅ Cleans previous build
- ✅ Compiles source code
- ✅ Compiles test code
- ✅ Validates project structure

**Best for**: Checking for compilation errors before running tests

---

### 4. **view-reports.bat** - Open Test Reports
**Purpose**: Open generated test reports in your default browser

**How to use**:
```cmd
Double-click: view-reports.bat
OR
Command line: view-reports.bat
```

**What it does**:
- ✅ Opens latest Extent Report
- ✅ Opens Cucumber Report
- ✅ Launches reports in default browser

**Best for**: Viewing test results after execution

---

## Report Locations

After test execution, reports are generated in:

### Extent Report
```
📁 reports/
   └── ExtentReport_YYYY-MM-DD_HH-MM-SS.html
```

### Cucumber Report
```
📁 target/
   ├── cucumber-report.html
   └── cucumber-report.json
```

---

## Step-by-Step Usage Guide

### For First Time Users:

1. **Build the project**:
   ```cmd
   Double-click build-project.bat
   ```

2. **Run the tests**:
   ```cmd
   Double-click run-tests.bat
   ```

3. **View the reports**:
   - Extent Report opens automatically
   - OR double-click view-reports.bat

### For Development/Testing:

1. **Make code changes**
2. **Run quick tests**:
   ```cmd
   Double-click run-tests-quick.bat
   ```

3. **Check reports**:
   ```cmd
   Double-click view-reports.bat
   ```

---

## Script Behavior

### On Success
- ✅ Displays "ALL TESTS EXECUTED SUCCESSFULLY!"
- ✅ Shows location of generated reports
- ✅ Automatically opens Extent Report
- ✅ Waits for user input before closing

### On Failure
- ❌ Displays "TEST EXECUTION FAILED!"
- ❌ Shows error information
- ❌ Provides report locations for investigation
- ❌ Waits for user input before closing

---

## Environment Variables

The batch scripts automatically set:
- **JAVA_HOME**: C:\jdk-11.0.21+9
- **Maven HOME**: C:\apache-maven-3.8.6

To modify these paths, edit the batch files and update:
```batch
set JAVA_HOME=<your-java-path>
set PATH=<your-maven-path>\bin;%PATH%
```

---

## Troubleshooting

### Issue: "Java is not installed"
**Solution**: Verify Java installation path and update JAVA_HOME in batch files

### Issue: "Maven is not installed"
**Solution**: Verify Maven installation and update PATH variable

### Issue: Reports not opening
**Solution**: Manually navigate to report locations mentioned above

### Issue: Tests fail with timeout
**Solution**: Increase timeout values in ConfigReader.java

---

## Custom Usage

To customize test execution, modify the Maven commands in batch files:

```batch
REM Run specific feature
mvn test -Dcucumber.filter.name="Successful Login"

REM Run with debug output
mvn test -X

REM Run with specific thread count
mvn test -DthreadCount=5
```

---

## Tips & Best Practices

1. **Always run build-project.bat first** if you made code changes
2. **Use run-tests-quick.bat** for rapid testing during development
3. **Use run-tests.bat** for final/comprehensive test runs
4. **Keep batch files in project root** for easy access
5. **Set Windows Task Scheduler** to run tests automatically

---

## Report Analysis

### Extent Report Features
- 📊 Test statistics and graphs
- 🎨 Beautiful interactive dashboard
- 📝 Detailed test logs
- ⚠️ Error stack traces
- 🖥️ System information capture

### Cucumber Report Features
- 📋 Gherkin scenario details
- ✅ Pass/Fail status per step
- 📌 Feature-wise breakdown
- 🔗 JSON data export

---

## Advanced: Command Line Usage

```cmd
REM Run from command line directly
C:\OrangeHRM-Playwright-BDD> run-tests.bat

REM With logging
C:\OrangeHRM-Playwright-BDD> run-tests.bat > test_log.txt 2>&1

REM Run specific tests only
mvn test -Dtest=TestRunner
```

---

## Support & Documentation

For more information, refer to:
- 📖 README.md (Main project documentation)
- 🔧 pom.xml (Dependencies and build configuration)
- 📝 Feature files (src/test/resources/features/)
- 💻 Step definitions (src/test/java/com/orangehrm/stepdefinitions/)

---

**Happy Testing!** 🎯
