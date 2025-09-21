# OrangeHRM Automation Test Framework

A comprehensive Selenium WebDriver test automation framework for OrangeHRM Demo application testing using Java, Maven, TestNG, and ExtentReports.

## 🎯 Assignment Objective

Build a maintainable automation framework for OrangeHRM Demo with complete test coverage for all 6 modules:
- **Login Functionality** - Valid/invalid login scenarios
- **PIM Module** - Employee management (Add, Search, Update, Delete)
- **Admin Module** - User management (Add, Search, Update, Delete)
- **Leave Module** - Leave assignment and management
- **Time Module** - Timesheet creation and management
- **Logout** - Logout functionality and session management

## 🚀 Framework Features

### Core Technologies
- **Java 11+** - Programming language
- **Selenium WebDriver 4.15.0** - Web automation
- **TestNG 7.8.0** - Test framework
- **Maven** - Build and dependency management
- **ExtentReports 5.1.1** - HTML reporting
- **Log4j 2.20.0** - Logging framework

### Framework Architecture
- **Page Object Model (POM)** - Maintainable and reusable test code
- **WebDriverManager** - Automatic driver management
- **Centralized Configuration** - Properties-based configuration
- **Data-Driven Testing** - JSON/Excel data providers
- **Comprehensive Logging** - Log4j with multiple appenders
- **Screenshot Capture** - Automatic screenshots on failures
- **Cross-browser Support** - Chrome, Firefox, Edge, Safari
- **Parallel Execution** - Multi-threaded test execution
- **Soft Assertions** - Non-critical validations
- **Error Handling** - Robust error handling and recovery

## 📋 Prerequisites

- **Java 11 or higher**
- **Maven 3.6 or higher**
- **Chrome, Firefox, Edge, or Safari browser**
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)
- **Internet connection** (for WebDriverManager and application access)

## 🛠️ Setup Instructions

### 1. Download and Extract Project
```bash
# Navigate to your projects directory
cd /path/to/your/projects

# Extract the downloaded project
unzip Selenium_hrms.zip
cd Selenium_hrms
```

### 2. Verify Prerequisites
```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

### 3. Install Dependencies
```bash
# Clean and install all dependencies
mvn clean install

# Or just compile
mvn clean compile
```

### 4. Verify Setup
```bash
# Run a simple test to verify setup
mvn test -Dtest=LoginTest#testValidLogin
```

## 🧪 Running Tests

### Run All Tests
```bash
# Run complete test suite
mvn test

# Run with specific browser
mvn test -Dbrowser=firefox

# Run in headless mode
mvn test -Dheadless=true
```

### Run Specific Test Modules
```bash
# Run only Login tests
mvn test -Dtest=LoginTest

# Run only PIM tests
mvn test -Dtest=PimTest

# Run only Admin tests
mvn test -Dtest=AdminTest
```

### Run Individual Test Methods
```bash
# Run specific test method
mvn test -Dtest=LoginTest#testValidLogin

# Run multiple test methods
mvn test -Dtest=LoginTest#testValidLogin,LoginTest#testInvalidLogin
```

### Run Tests in Parallel
```bash
# Run tests in parallel (2 threads)
mvn test -Dparallel=methods -DthreadCount=2

# Run test classes in parallel
mvn test -Dparallel=classes -DthreadCount=3
```

## 📁 Project Structure

```
Selenium_hrms/
├── src/
│   ├── main/java/com/hrms/
│   │   ├── pages/                      # Page Object classes
│   │   │   ├── BasePage.java          # Base page with common functionality
│   │   │   ├── LoginPage.java         # Login page object
│   │   │   ├── DashboardPage.java     # Dashboard page object
│   │   │   ├── PimPage.java          # PIM module page object
│   │   │   ├── AdminPage.java        # Admin module page object
│   │   │   ├── LeavePage.java        # Leave module page object
│   │   │   └── TimePage.java         # Time module page object
│   │   └── utils/                     # Utility classes
│   │       ├── ConfigReader.java     # Configuration management
│   │       ├── DriverManager.java    # WebDriver management
│   │       ├── WaitHelper.java       # Wait utilities
│   │       ├── ScreenshotUtil.java   # Screenshot utilities
│   │       ├── DataProviderUtil.java # Data provider utilities
│   │       ├── Logger.java           # Logging utilities
│   │       └── ExtentReportManager.java # Report management
│   └── test/
│       ├── java/com/hrms/tests/       # Test classes
│       │   ├── BaseTest.java         # Base test class
│       │   ├── LoginTest.java        # Login module tests
│       │   ├── DashboardTest.java    # Dashboard module tests
│       │   ├── PimTest.java          # PIM module tests
│       │   ├── AdminTest.java        # Admin module tests
│       │   ├── LeaveTest.java        # Leave module tests
│       │   ├── TimeTest.java         # Time module tests
│       │   └── LogoutTest.java       # Logout module tests
│       └── resources/
│           ├── config.properties     # Configuration file
│           ├── testng.xml           # TestNG suite configuration
│           ├── log4j2.xml          # Log4j configuration
│           └── testdata/            # Test data files
│               ├── login_data.json
│               ├── employee_data.json
│               ├── user_data.json
│               ├── leave_data.json
│               └── timesheet_data.json
├── target/                           # Maven build output
│   ├── screenshots/                  # Test failure screenshots
│   ├── reports/                      # ExtentReports HTML reports
│   └── logs/                        # Log4j log files
├── pom.xml                          # Maven configuration
├── README.md                        # This file
├── TEST_COVERAGE_MATRIX.md         # Test coverage documentation
└── .gitignore                      # Git ignore file
```

## 🔧 Configuration

### Browser Configuration
```properties
# Supported browsers: chrome, firefox, edge, safari
browser=chrome
headless=false
window.maximize=true
```

### Application URLs
```properties
base.url=https://opensource-demo.orangehrmlive.com/
login.url=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
dashboard.url=https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index
pim.url=https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList
admin.url=https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers
leave.url=https://opensource-demo.orangehrmlive.com/web/index.php/leave/viewLeaveList
time.url=https://opensource-demo.orangehrmlive.com/web/index.php/time/viewTimeSheet
```

### Test Data Configuration
```properties
admin.username=Admin
admin.password=admin123
default.username=testuser
default.password=testpass123
```

### Timeout Settings
```properties
implicit.wait=10
explicit.wait=20
page.load.timeout=30
```

### Reporting Configuration
```properties
report.path=target/reports/
report.name=HRMS_Test_Report.html
extent.report.title=OrangeHRM Automation Test Report
extent.report.name=HRMS Test Execution Report
```

## 📊 Test Reports

### ExtentReports (Primary)
- **Location**: `target/reports/HRMS_Test_Report_YYYYMMDD_HHMMSS.html`
- **Features**: Interactive HTML reports with screenshots, logs, and detailed test results
- **Categories**: Tests grouped by modules
- **Screenshots**: Automatic capture on failures

### TestNG Reports
- **Location**: `target/surefire-reports/`
- **Features**: Standard TestNG HTML reports
- **Includes**: Test results, execution times, and failure details

### Log4j Logs
- **Location**: `target/logs/`
- **Files**: 
  - `automation.log` - Main log file
  - `application.log` - Application logs
- **Rotation**: Automatic log rotation based on size and time

### Screenshots
- **Location**: `target/screenshots/`
- **Naming**: `{testName}_{timestamp}_{additionalInfo}.png`
- **Capture**: On test failures and configurable on success

## 🧩 Test Coverage

### Module Coverage
| Module | Test Cases | Coverage |
|--------|------------|----------|
| Login | 8 | 100% |
| Dashboard | 5 | 100% |
| PIM | 8 | 100% |
| Admin | 8 | 100% |
| Leave | 10 | 100% |
| Time | 10 | 100% |
| Logout | 7 | 100% |
| **Total** | **56** | **100%** |

### Test Types
- **Positive Tests**: 37 (66%)
- **Negative Tests**: 11 (20%)
- **Edge Cases**: 8 (14%)

### Features Covered
- ✅ User authentication and authorization
- ✅ Employee management (CRUD operations)
- ✅ User management (CRUD operations)
- ✅ Leave management and assignment
- ✅ Timesheet creation and management
- ✅ Data validation and error handling
- ✅ UI navigation and interaction
- ✅ Cross-browser compatibility

## 🧩 Adding New Tests

### 1. Create Page Object
```java
public class NewPage extends BasePage {
    @FindBy(id = "element-id")
    private WebElement element;
    
    public void performAction() {
        clickElement(element);
        logTestStep("Performed action on element");
    }
}
```

### 2. Create Test Class
```java
public class NewTest extends BaseTest {
    @Test(description = "Test new functionality")
    public void testNewFunctionality() {
        setTestName("testNewFunctionality");
        logTestStep("Starting new functionality test");
        
        // Test implementation
        Assert.assertTrue(condition, "Expected result");
        
        logTestPass("Test completed successfully");
    }
}
```

### 3. Add Test Data
```json
{
  "test_data": [
    {
      "field1": "value1",
      "field2": "value2"
    }
  ]
}
```

### 4. Update TestNG Suite
Add your test class to `src/test/resources/testng.xml`:
```xml
<test name="New Module Tests">
    <classes>
        <class name="com.hrms.tests.NewTest"/>
    </classes>
</test>
```

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver Issues**
   ```bash
   # Clear WebDriver cache
   rm -rf ~/.cache/selenium
   
   # Update WebDriverManager
   mvn clean compile
   ```

2. **Test Failures**
   - Check screenshots in `target/screenshots/`
   - Review logs in `target/logs/`
   - Verify application accessibility
   - Check element selectors

3. **Maven Issues**
   ```bash
   # Clear Maven cache
   mvn clean
   
   # Force update dependencies
   mvn clean install -U
   ```

4. **Browser Issues**
   - Ensure browser is installed and updated
   - Check browser compatibility
   - Verify WebDriver version compatibility

### Debug Mode
```bash
# Run with debug information
mvn test -X

# Run with specific log level
mvn test -Dlog4j.configurationFile=src/test/resources/log4j2.xml
```

## 📝 Best Practices

### Code Organization
1. **Page Object Model**: Keep page objects separate from test logic
2. **Wait Strategies**: Use explicit waits instead of Thread.sleep()
3. **Test Data**: Use external files for test data management
4. **Assertions**: Use meaningful assertion messages
5. **Logging**: Add comprehensive logging for debugging

### Test Design
1. **Test Independence**: Each test should be independent
2. **Data Cleanup**: Clean up test data after execution
3. **Error Handling**: Implement robust error handling
4. **Screenshots**: Take screenshots on failures for debugging
5. **Parallel Execution**: Use parallel execution for faster test runs

### Maintenance
1. **Regular Updates**: Keep dependencies updated
2. **Selector Maintenance**: Update selectors when UI changes
3. **Test Data**: Keep test data current with application
4. **Documentation**: Keep documentation updated

## 🤝 Contributing

1. Follow the existing code structure and naming conventions
2. Add proper comments and documentation
3. Write meaningful test names and descriptions
4. Ensure all tests pass before submitting
5. Update test coverage matrix if adding new tests

## 📄 License

This project is created for educational and testing purposes as part of the OrangeHRM automation assignment.

## 📞 Support

For issues and questions:
1. Check the troubleshooting section
2. Review test reports and screenshots
3. Verify configuration settings
4. Check logs for detailed error information

## 🎯 Assignment Deliverables

✅ **Source Code** - Complete Java Selenium TestNG framework
✅ **Page Object Model** - All 6 modules implemented
✅ **Utility Classes** - Comprehensive utility layer
✅ **Test Data** - JSON/Properties data management
✅ **Logging** - Log4j integration
✅ **Reporting** - ExtentReports integration
✅ **Documentation** - README and Test Coverage Matrix
✅ **Test Coverage** - 100% coverage across all modules

---

**Framework Version**: 1.0.0  
**Test Coverage**: 100%  
**Last Updated**: [Current Date]  

**Happy Testing! 🎉**

