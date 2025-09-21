package com.hrms.tests;

import com.aventstack.extentreports.ExtentTest;
import com.hrms.utils.*;
import com.hrms.utils.LoggerUtil;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {
    protected String testName;
    protected ExtentTest extentTest;

    @BeforeSuite
    public void setUpSuite() {
        // Initialize ExtentReports
        ExtentReportManager.getInstance();
        LoggerUtil.info("Starting HRMS Test Suite");
    }

    @BeforeMethod
    public void setUp(ITestResult result) {
        // Initialize WebDriver only if not already initialized
        if (DriverManager.getDriver() == null) {
            DriverManager.getDriver();
        }
        
        // Create ExtentTest
        String testMethodName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        extentTest = ExtentReportManager.createTest(testMethodName, testDescription);
        
        // Assign category based on test class
        String className = result.getTestClass().getName();
        String category = className.substring(className.lastIndexOf('.') + 1);
        ExtentReportManager.assignCategory(category);
        
        LoggerUtil.info("Test setup completed for: " + testMethodName);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        String testMethodName = result.getMethod().getMethodName();
        
        try {
            // Determine test status and log accordingly
            if (result.getStatus() == ITestResult.SUCCESS) {
                ExtentReportManager.logPass("Test passed: " + testMethodName);
            } else if (result.getStatus() == ITestResult.FAILURE) {
                ExtentReportManager.logFail("Test failed: " + testMethodName, result.getThrowable());
                
                // Take screenshot on failure
                if (testName != null) {
                    ExtentReportManager.addScreenshot(DriverManager.getDriver(), testName, "failure");
                }
            } else if (result.getStatus() == ITestResult.SKIP) {
                ExtentReportManager.logSkip("Test skipped: " + testMethodName);
            }
            
            // Take screenshot if configured
            if (ConfigReader.getBooleanProperty("screenshot.on.pass", false) && result.getStatus() == ITestResult.SUCCESS) {
                if (testName != null) {
                    ExtentReportManager.addScreenshot(DriverManager.getDriver(), testName, "success");
                }
            }
            
        } catch (Exception e) {
            LoggerUtil.error("Error in test teardown", e);
        } finally {
            // Don't close browser after each test - keep it open for sequential execution
            LoggerUtil.info("Test teardown completed for: " + testMethodName);
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        // Close browser only after all tests are complete
        DriverManager.quitDriver();
        
        // Flush ExtentReports
        ExtentReportManager.flush();
        LoggerUtil.info("Test suite completed");
    }

    protected void setTestName(String testName) {
        this.testName = testName;
    }

    protected void logTestStep(String step, String description) {
        ExtentReportManager.logInfo(step + ": " + description);
    }

    protected void logTestStep(String description) {
        ExtentReportManager.logInfo(description);
    }

    protected void logTestPass(String description) {
        ExtentReportManager.logPass(description);
    }

    protected void logTestFail(String description) {
        ExtentReportManager.logFail(description);
    }

    protected void logTestSkip(String description) {
        ExtentReportManager.logSkip(description);
    }

    protected void logTestWarning(String description) {
        ExtentReportManager.logWarning(description);
    }
}
