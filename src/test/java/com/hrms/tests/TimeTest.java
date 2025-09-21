package com.hrms.tests;

import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;
import com.hrms.pages.TimePage;
import com.hrms.utils.DataProviderUtil;
import com.hrms.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class TimeTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private TimePage timePage;

    @BeforeMethod
    public void setUp(ITestResult result) {
        super.setUp(result);
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        timePage = new TimePage();
        
        // Login before each test
        loginPage.navigateToLoginPage();
        loginPage.loginWithAdminCredentials();
    }

    @Test(description = "Verify Time page navigation")
    public void testTimePageNavigation() {
        setTestName("testTimePageNavigation");
        LoggerUtil.info("Starting test: testTimePageNavigation");
        
        try {
            // Navigate to Time page
            timePage.navigateToTimePage();
            
            // Verify Time page is displayed
            Assert.assertTrue(timePage.isTimePageDisplayed(), "Time page should be displayed");
            
            LoggerUtil.info("Test testTimePageNavigation completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testTimePageNavigation failed", e);
            timePage.takeScreenshot("testTimePageNavigation", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to My Timesheets")
    public void testNavigateToMyTimesheets() {
        setTestName("testNavigateToMyTimesheets");
        LoggerUtil.info("Starting test: testNavigateToMyTimesheets");
        
        try {
            // Navigate to Time page
            timePage.navigateToTimePage();
            
            // Navigate to Timesheets
            timePage.navigateToTimesheets();
            
            // Navigate to My Timesheets
            timePage.navigateToMyTimesheets();
            
            LoggerUtil.info("Test testNavigateToMyTimesheets completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToMyTimesheets failed", e);
            timePage.takeScreenshot("testNavigateToMyTimesheets", "failure");
            throw e;
        }
    }

    @Test(description = "Create timesheet with valid data", dataProvider = "validTimesheets")
    public void testCreateTimesheet(Map<String, String> timesheetData) {
        setTestName("testCreateTimesheet_" + timesheetData.get("project"));
        LoggerUtil.info("Starting test: testCreateTimesheet for " + timesheetData.get("project"));
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Click Create Timesheet
            timePage.clickCreateTimesheet();
            
            // Create timesheet
            timePage.createTimesheet(
                timesheetData.get("project"),
                timesheetData.get("activity"),
                "8.00",
                timesheetData.get("mondayComment")
            );
            
            // Verify success message
            Assert.assertTrue(timePage.isSuccessMessageDisplayed(), "Success message should be displayed after creating timesheet");
            
            LoggerUtil.info("Test testCreateTimesheet completed successfully for " + timesheetData.get("project"));
        } catch (Exception e) {
            LoggerUtil.error("Test testCreateTimesheet failed for " + timesheetData.get("project"), e);
            timePage.takeScreenshot("testCreateTimesheet_" + timesheetData.get("project"), "failure");
            throw e;
        }
    }

    @Test(description = "Create full timesheet for the week")
    public void testCreateFullTimesheet() {
        setTestName("testCreateFullTimesheet");
        LoggerUtil.info("Starting test: testCreateFullTimesheet");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Click Create Timesheet
            timePage.clickCreateTimesheet();
            
            // Create full timesheet
            String[] times = {"8.00", "8.00", "8.00", "8.00", "8.00", "0.00", "0.00"};
            String[] comments = {
                "Meeting with clients",
                "Documentation review",
                "Requirements analysis",
                "Stakeholder meeting",
                "Final review",
                "",
                ""
            };
            
            timePage.createFullTimesheet("OrangeHRM", "Requirement Gathering", times, comments);
            
            // Verify success message
            Assert.assertTrue(timePage.isSuccessMessageDisplayed(), "Success message should be displayed after creating full timesheet");
            
            LoggerUtil.info("Test testCreateFullTimesheet completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testCreateFullTimesheet failed", e);
            timePage.takeScreenshot("testCreateFullTimesheet", "failure");
            throw e;
        }
    }

    @Test(description = "Edit existing timesheet")
    public void testEditTimesheet() {
        setTestName("testEditTimesheet");
        LoggerUtil.info("Starting test: testEditTimesheet");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Click Edit Timesheet
            timePage.clickEditTimesheet();
            
            // Update timesheet
            String[] times = {"8.00", "8.00", "8.00", "8.00", "8.00", "0.00", "0.00"};
            String[] comments = {
                "Updated meeting with clients",
                "Updated documentation review",
                "Updated requirements analysis",
                "Updated stakeholder meeting",
                "Updated final review",
                "",
                ""
            };
            
            timePage.createFullTimesheet("OrangeHRM", "Development", times, comments);
            
            // Submit timesheet
            timePage.submitTimesheet();
            
            // Verify success message
            Assert.assertTrue(timePage.isSuccessMessageDisplayed(), "Success message should be displayed after editing timesheet");
            
            LoggerUtil.info("Test testEditTimesheet completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testEditTimesheet failed", e);
            timePage.takeScreenshot("testEditTimesheet", "failure");
            throw e;
        }
    }

    @Test(description = "Submit timesheet")
    public void testSubmitTimesheet() {
        setTestName("testSubmitTimesheet");
        LoggerUtil.info("Starting test: testSubmitTimesheet");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Click Edit Timesheet
            timePage.clickEditTimesheet();
            
            // Submit timesheet
            timePage.submitTimesheet();
            
            // Verify success message
            Assert.assertTrue(timePage.isSuccessMessageDisplayed(), "Success message should be displayed after submitting timesheet");
            
            LoggerUtil.info("Test testSubmitTimesheet completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testSubmitTimesheet failed", e);
            timePage.takeScreenshot("testSubmitTimesheet", "failure");
            throw e;
        }
    }

    @Test(description = "Reset timesheet")
    public void testResetTimesheet() {
        setTestName("testResetTimesheet");
        LoggerUtil.info("Starting test: testResetTimesheet");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Click Edit Timesheet
            timePage.clickEditTimesheet();
            
            // Reset timesheet
            timePage.resetTimesheet();
            
            LoggerUtil.info("Test testResetTimesheet completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testResetTimesheet failed", e);
            timePage.takeScreenshot("testResetTimesheet", "failure");
            throw e;
        }
    }

    @Test(description = "Search timesheet by date")
    public void testSearchTimesheet() {
        setTestName("testSearchTimesheet");
        LoggerUtil.info("Starting test: testSearchTimesheet");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Search for timesheet
            String searchDate = "2024-01-15";
            boolean timesheetFound = timePage.isTimesheetFound(searchDate);
            
            if (timesheetFound) {
                LoggerUtil.info("Timesheet found for date: " + searchDate);
            } else {
                LoggerUtil.info("No timesheet found for date: " + searchDate);
            }
            
            LoggerUtil.info("Test testSearchTimesheet completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testSearchTimesheet failed", e);
            timePage.takeScreenshot("testSearchTimesheet", "failure");
            throw e;
        }
    }

    @Test(description = "Verify timesheet status")
    public void testTimesheetStatus() {
        setTestName("testTimesheetStatus");
        LoggerUtil.info("Starting test: testTimesheetStatus");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Get timesheet status
            String searchDate = "2024-01-15";
            String status = timePage.getTimesheetStatus(searchDate);
            
            if (!status.isEmpty()) {
                LoggerUtil.info("Timesheet status for " + searchDate + ": " + status);
            } else {
                LoggerUtil.info("No timesheet found for date: " + searchDate);
            }
            
            LoggerUtil.info("Test testTimesheetStatus completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testTimesheetStatus failed", e);
            timePage.takeScreenshot("testTimesheetStatus", "failure");
            throw e;
        }
    }

    @Test(description = "Verify timesheet count")
    public void testTimesheetCount() {
        setTestName("testTimesheetCount");
        LoggerUtil.info("Starting test: testTimesheetCount");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Get timesheet count
            int timesheetCount = timePage.getTimesheetCount();
            LoggerUtil.info("Total timesheets found: " + timesheetCount);
            
            LoggerUtil.info("Test testTimesheetCount completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testTimesheetCount failed", e);
            timePage.takeScreenshot("testTimesheetCount", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to Employee Timesheets")
    public void testNavigateToEmployeeTimesheets() {
        setTestName("testNavigateToEmployeeTimesheets");
        LoggerUtil.info("Starting test: testNavigateToEmployeeTimesheets");
        
        try {
            // Navigate to Time page
            timePage.navigateToTimePage();
            
            // Navigate to Timesheets
            timePage.navigateToTimesheets();
            
            // Navigate to Employee Timesheets
            timePage.navigateToEmployeeTimesheets();
            
            LoggerUtil.info("Test testNavigateToEmployeeTimesheets completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToEmployeeTimesheets failed", e);
            timePage.takeScreenshot("testNavigateToEmployeeTimesheets", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to Reports")
    public void testNavigateToReports() {
        setTestName("testNavigateToReports");
        LoggerUtil.info("Starting test: testNavigateToReports");
        
        try {
            // Navigate to Time page
            timePage.navigateToTimePage();
            
            // Navigate to Reports
            timePage.navigateToReports();
            
            LoggerUtil.info("Test testNavigateToReports completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToReports failed", e);
            timePage.takeScreenshot("testNavigateToReports", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to Project Info")
    public void testNavigateToProjectInfo() {
        setTestName("testNavigateToProjectInfo");
        LoggerUtil.info("Starting test: testNavigateToProjectInfo");
        
        try {
            // Navigate to Time page
            timePage.navigateToTimePage();
            
            // Navigate to Project Info
            timePage.navigateToProjectInfo();
            
            LoggerUtil.info("Test testNavigateToProjectInfo completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToProjectInfo failed", e);
            timePage.takeScreenshot("testNavigateToProjectInfo", "failure");
            throw e;
        }
    }

    @Test(description = "Clear timesheet form")
    public void testClearTimesheetForm() {
        setTestName("testClearTimesheetForm");
        LoggerUtil.info("Starting test: testClearTimesheetForm");
        
        try {
            // Navigate to My Timesheets
            timePage.navigateToTimePage();
            timePage.navigateToTimesheets();
            timePage.navigateToMyTimesheets();
            
            // Click Create Timesheet
            timePage.clickCreateTimesheet();
            
            // Clear form
            timePage.clearTimesheetForm();
            
            LoggerUtil.info("Test testClearTimesheetForm completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testClearTimesheetForm failed", e);
            timePage.takeScreenshot("testClearTimesheetForm", "failure");
            throw e;
        }
    }

    @DataProvider(name = "validTimesheets")
    public Object[][] getValidTimesheets() {
        return DataProviderUtil.getJsonData("timesheet_data.json", "valid_timesheets");
    }
}
