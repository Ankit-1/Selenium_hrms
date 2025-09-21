package com.hrms.tests;

import com.hrms.pages.DashboardPage;
import com.hrms.pages.LeavePage;
import com.hrms.pages.LoginPage;
import com.hrms.utils.DataProviderUtil;
import com.hrms.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class LeaveTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private LeavePage leavePage;

    @BeforeMethod
    public void setUp(ITestResult result) {
        super.setUp(result);
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        leavePage = new LeavePage();
        
        // Login before each test
        loginPage.navigateToLoginPage();
        loginPage.loginWithAdminCredentials();
    }

    @Test(description = "Verify Leave page navigation")
    public void testLeavePageNavigation() {
        setTestName("testLeavePageNavigation");
        LoggerUtil.info("Starting test: testLeavePageNavigation");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Verify Leave page is displayed
            Assert.assertTrue(leavePage.isLeavePageDisplayed(), "Leave page should be displayed");
            
            LoggerUtil.info("Test testLeavePageNavigation completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLeavePageNavigation failed", e);
            leavePage.takeScreenshot("testLeavePageNavigation", "failure");
            throw e;
        }
    }

    @Test(description = "Apply leave with valid data", dataProvider = "validLeaves")
    public void testApplyLeave(Map<String, String> leaveData) {
        setTestName("testApplyLeave_" + leaveData.get("leaveType"));
        LoggerUtil.info("Starting test: testApplyLeave for " + leaveData.get("leaveType"));
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Apply Leave
            leavePage.clickApplyLeave();
            
            // Apply leave
            leavePage.applyLeave(
                leaveData.get("leaveType"),
                leaveData.get("fromDate"),
                leaveData.get("toDate"),
                leaveData.get("comment"),
                leaveData.get("partialDays"),
                leaveData.get("duration")
            );
            
            // Handle insufficient balance popup if present
            leavePage.handleInsufficientBalancePopup();
            
            // Verify success message
            Assert.assertTrue(leavePage.isSuccessMessageDisplayed(), "Success message should be displayed after applying leave");
            
            LoggerUtil.info("Test testApplyLeave completed successfully for " + leaveData.get("leaveType"));
        } catch (Exception e) {
            LoggerUtil.error("Test testApplyLeave failed for " + leaveData.get("leaveType"), e);
            leavePage.takeScreenshot("testApplyLeave_" + leaveData.get("leaveType"), "failure");
            throw e;
        }
    }

    @Test(description = "Apply leave with time specification")
    public void testApplyLeaveWithTime() {
        setTestName("testApplyLeaveWithTime");
        LoggerUtil.info("Starting test: testApplyLeaveWithTime");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Apply Leave
            leavePage.clickApplyLeave();
            
            // Apply leave with time
            leavePage.applyLeaveWithTime(
                "US - Vacation",
                "2024-01-15",
                "2024-01-15",
                "Personal appointment",
                "09:00",
                "17:00"
            );
            
            // Handle insufficient balance popup if present
            leavePage.handleInsufficientBalancePopup();
            
            // Verify success message
            Assert.assertTrue(leavePage.isSuccessMessageDisplayed(), "Success message should be displayed after applying leave with time");
            
            LoggerUtil.info("Test testApplyLeaveWithTime completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testApplyLeaveWithTime failed", e);
            leavePage.takeScreenshot("testApplyLeaveWithTime", "failure");
            throw e;
        }
    }

    @Test(description = "Apply leave with invalid data", dataProvider = "invalidLeaves")
    public void testApplyLeaveWithInvalidData(Map<String, String> leaveData) {
        setTestName("testApplyLeaveWithInvalidData_" + leaveData.get("leaveType"));
        LoggerUtil.info("Starting test: testApplyLeaveWithInvalidData for " + leaveData.get("leaveType"));
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Apply Leave
            leavePage.clickApplyLeave();
            
            // Apply leave with invalid data
            leavePage.applyLeave(
                leaveData.get("leaveType"),
                leaveData.get("fromDate"),
                leaveData.get("toDate"),
                leaveData.get("comment"),
                "All Days",
                "Full Day"
            );
            
            // Verify error message is displayed
            Assert.assertTrue(leavePage.isErrorMessageDisplayed(), "Error message should be displayed for invalid leave data");
            
            // Verify specific error message
            String errorMessage = leavePage.getErrorMessage();
            Assert.assertTrue(errorMessage.contains(leaveData.get("expectedError")), 
                "Error message should contain: " + leaveData.get("expectedError"));
            
            LoggerUtil.info("Test testApplyLeaveWithInvalidData completed successfully for " + leaveData.get("leaveType"));
        } catch (Exception e) {
            LoggerUtil.error("Test testApplyLeaveWithInvalidData failed for " + leaveData.get("leaveType"), e);
            leavePage.takeScreenshot("testApplyLeaveWithInvalidData_" + leaveData.get("leaveType"), "failure");
            throw e;
        }
    }

    @Test(description = "Verify leave balance information")
    public void testLeaveBalanceInfo() {
        setTestName("testLeaveBalanceInfo");
        LoggerUtil.info("Starting test: testLeaveBalanceInfo");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Apply Leave
            leavePage.clickApplyLeave();
            
            // Get leave balance information
            String balanceInfo = leavePage.getLeaveBalanceInfo();
            Assert.assertFalse(balanceInfo.isEmpty(), "Leave balance information should be displayed");
            
            LoggerUtil.info("Test testLeaveBalanceInfo completed successfully. Balance info: " + balanceInfo);
        } catch (Exception e) {
            LoggerUtil.error("Test testLeaveBalanceInfo failed", e);
            leavePage.takeScreenshot("testLeaveBalanceInfo", "failure");
            throw e;
        }
    }

    @Test(description = "Test insufficient balance popup handling")
    public void testInsufficientBalancePopup() {
        setTestName("testInsufficientBalancePopup");
        LoggerUtil.info("Starting test: testInsufficientBalancePopup");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Apply Leave
            leavePage.clickApplyLeave();
            
            // Try to apply leave with dates that might cause insufficient balance
            leavePage.applyLeave(
                "US - Vacation",
                "2024-12-25",
                "2024-12-30",
                "Holiday vacation",
                "All Days",
                "Full Day"
            );
            
            // Check if insufficient balance popup is displayed
            boolean popupDisplayed = leavePage.isInsufficientBalancePopupDisplayed();
            
            if (popupDisplayed) {
                // Handle the popup
                leavePage.handleInsufficientBalancePopup();
                LoggerUtil.info("Insufficient balance popup handled successfully");
            } else {
                LoggerUtil.info("No insufficient balance popup displayed");
            }
            
            LoggerUtil.info("Test testInsufficientBalancePopup completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testInsufficientBalancePopup failed", e);
            leavePage.takeScreenshot("testInsufficientBalancePopup", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to My Leave")
    public void testNavigateToMyLeave() {
        setTestName("testNavigateToMyLeave");
        LoggerUtil.info("Starting test: testNavigateToMyLeave");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click My Leave
            leavePage.clickMyLeave();
            
            LoggerUtil.info("Test testNavigateToMyLeave completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToMyLeave failed", e);
            leavePage.takeScreenshot("testNavigateToMyLeave", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to Entitlements")
    public void testNavigateToEntitlements() {
        setTestName("testNavigateToEntitlements");
        LoggerUtil.info("Starting test: testNavigateToEntitlements");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Entitlements
            leavePage.clickEntitlements();
            
            LoggerUtil.info("Test testNavigateToEntitlements completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToEntitlements failed", e);
            leavePage.takeScreenshot("testNavigateToEntitlements", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to Reports")
    public void testNavigateToReports() {
        setTestName("testNavigateToReports");
        LoggerUtil.info("Starting test: testNavigateToReports");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Reports
            leavePage.clickReports();
            
            LoggerUtil.info("Test testNavigateToReports completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToReports failed", e);
            leavePage.takeScreenshot("testNavigateToReports", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to Configure")
    public void testNavigateToConfigure() {
        setTestName("testNavigateToConfigure");
        LoggerUtil.info("Starting test: testNavigateToConfigure");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Configure
            leavePage.clickConfigure();
            
            LoggerUtil.info("Test testNavigateToConfigure completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToConfigure failed", e);
            leavePage.takeScreenshot("testNavigateToConfigure", "failure");
            throw e;
        }
    }

    @Test(description = "Clear leave form")
    public void testClearLeaveForm() {
        setTestName("testClearLeaveForm");
        LoggerUtil.info("Starting test: testClearLeaveForm");
        
        try {
            // Navigate to Leave page
            leavePage.navigateToLeavePage();
            
            // Click Apply Leave
            leavePage.clickApplyLeave();
            
            // Clear form
            leavePage.clearLeaveForm();
            
            LoggerUtil.info("Test testClearLeaveForm completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testClearLeaveForm failed", e);
            leavePage.takeScreenshot("testClearLeaveForm", "failure");
            throw e;
        }
    }

    @DataProvider(name = "validLeaves")
    public Object[][] getValidLeaves() {
        return DataProviderUtil.getJsonData("leave_data.json", "valid_leaves");
    }

    @DataProvider(name = "invalidLeaves")
    public Object[][] getInvalidLeaves() {
        return DataProviderUtil.getJsonData("leave_data.json", "invalid_leaves");
    }
}
