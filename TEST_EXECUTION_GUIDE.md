# Test Execution Guide

This guide explains how to run individual test suites and generate reports for the HRMS Test Automation Framework.

## Available Test Suites

| Test Suite | XML File | Description |
|------------|----------|-------------|
| Login | `testng-login.xml` | Login functionality tests |
| Dashboard | `testng-dashboard.xml` | Dashboard verification tests |
| PIM | `testng-pim.xml` | Employee management tests |
| Admin | `testng-admin.xml` | User management tests |
| Leave | `testng-leave.xml` | Leave assignment tests |
| Time | `testng-time.xml` | Timesheet management tests |
| Employee | `testng-employee.xml` | Employee CRUD operations |
| Logout | `testng-logout.xml` | Logout functionality tests |
| All | `testng-all.xml` | Complete test suite (parallel) |
| Sequential | `testng-sequential.xml` | Complete test suite (sequential, single browser) |

## Running Tests

### Method 1: Using Scripts (Recommended)

#### For Linux/Mac:
```bash
# Run individual test suite
./run-tests.sh login
./run-tests.sh dashboard
./run-tests.sh pim
./run-tests.sh admin
./run-tests.sh leave
./run-tests.sh time
./run-tests.sh employee
./run-tests.sh logout

# Run all tests (parallel)
./run-tests.sh all

# Run all tests sequentially (single browser)
./run-tests.sh sequential
```

#### For Windows:
```cmd
# Run individual test suite
run-tests.bat login
run-tests.bat dashboard
run-tests.bat pim
run-tests.bat admin
run-tests.bat leave
run-tests.bat time
run-tests.bat employee
run-tests.bat logout

# Run all tests (parallel)
run-tests.bat all

# Run all tests sequentially (single browser)
run-tests.bat sequential
```

### Method 2: Using Maven Commands

#### Run Individual Test Suite:
```bash
# Login tests
mvn clean test -DsuiteXmlFile=testng-login.xml

# Dashboard tests
mvn clean test -DsuiteXmlFile=testng-dashboard.xml

# PIM tests
mvn clean test -DsuiteXmlFile=testng-pim.xml

# Admin tests
mvn clean test -DsuiteXmlFile=testng-admin.xml

# Leave tests
mvn clean test -DsuiteXmlFile=testng-leave.xml

# Time tests
mvn clean test -DsuiteXmlFile=testng-time.xml

# Employee tests
mvn clean test -DsuiteXmlFile=testng-employee.xml

# Logout tests
mvn clean test -DsuiteXmlFile=testng-logout.xml
```

#### Run All Tests (Parallel):
```bash
mvn clean test -DsuiteXmlFile=testng-all.xml
```

#### Run All Tests Sequentially (Single Browser):
```bash
mvn clean test -DsuiteXmlFile=testng-sequential.xml
```

#### Run Original TestNG Suite:
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

## Test Reports

### 1. TestNG Reports
- **Location**: `target/surefire-reports/`
- **Main Report**: `target/surefire-reports/index.html`
- **Contains**: Test execution summary, pass/fail status, execution time

### 2. ExtentReports
- **Location**: `test-output/ExtentReport.html`
- **Contains**: Detailed test execution report with screenshots, logs, and step-by-step execution

### 3. Log Files
- **Location**: `logs/`
- **Contains**: Detailed execution logs with different log levels

## Configuration

### Browser Configuration
Edit `src/test/resources/config.properties` to modify:
- Browser type (chrome, firefox, edge)
- Headless mode
- Wait times
- URLs
- Screenshot settings

### Test Data
Test data is stored in JSON files under `src/test/resources/testdata/`:
- `login_data.json` - Login test data
- `employee_data.json` - Employee test data
- `user_data.json` - User management test data
- `leave_data.json` - Leave assignment test data
- `timesheet_data.json` - Timesheet test data

## Parallel Execution

To run tests in parallel, modify the TestNG XML files:

```xml
<suite name="Test Suite" parallel="methods" thread-count="3">
    <test name="Test">
        <classes>
            <class name="com.hrms.tests.LoginTest"/>
        </classes>
    </test>
</suite>
```

## Troubleshooting

### Common Issues:

1. **Browser not found**: Ensure Chrome/Firefox is installed
2. **Test data not found**: Check JSON file paths in `DataProviderUtil`
3. **Screenshot not captured**: Verify screenshot directory permissions
4. **Report not generated**: Check ExtentReports configuration

### Debug Mode:
Add `-Dlog4j.configurationFile=src/test/resources/log4j2.xml` to see detailed logs:

```bash
mvn clean test -DsuiteXmlFile=testng-login.xml -Dlog4j.configurationFile=src/test/resources/log4j2.xml
```

## Best Practices

1. **Run tests in order**: Login → Dashboard → PIM → Admin → Leave → Time → Logout
2. **Check reports**: Always review ExtentReports for detailed execution information
3. **Clean execution**: Use `mvn clean test` to ensure fresh execution
4. **Data isolation**: Each test should be independent and not rely on previous test data
5. **Screenshot analysis**: Review failure screenshots for debugging

## Example Execution Flow

```bash
# 1. Run login tests first
./run-tests.sh login

# 2. Check reports
open test-output/ExtentReport.html

# 3. Run specific module tests
./run-tests.sh pim

# 4. Run complete suite
./run-tests.sh all
```

## Report Locations Summary

| Report Type | Location | Description |
|-------------|----------|-------------|
| TestNG HTML | `target/surefire-reports/index.html` | Standard TestNG report |
| ExtentReports | `test-output/ExtentReport.html` | Detailed HTML report |
| Screenshots | `screenshots/` | Failure screenshots |
| Logs | `logs/` | Execution logs |
