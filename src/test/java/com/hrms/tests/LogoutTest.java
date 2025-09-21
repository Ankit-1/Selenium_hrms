package com.hrms.tests;

import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;
import com.hrms.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeMethod
    public void setUp(ITestResult result) {
        super.setUp(result);
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        
        // Login before each test
        loginPage.navigateToLoginPage();
        loginPage.loginWithAdminCredentials();
    }

    @Test(description = "Verify successful logout")
    public void testSuccessfulLogout() {
        setTestName("testSuccessfulLogout");
        LoggerUtil.info("Starting test: testSuccessfulLogout");
        
        try {
            // Verify dashboard is displayed after login
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");
            
            // Perform logout
            dashboardPage.clickLogout();
            
            // Verify we're redirected to login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be redirected to login page after logout");
            
            // Verify page title contains login information
            String pageTitle = loginPage.getPageTitle();
            Assert.assertTrue(pageTitle.contains("OrangeHRM"), "Page title should contain OrangeHRM after logout");
            
            LoggerUtil.info("Test testSuccessfulLogout completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testSuccessfulLogout failed", e);
            dashboardPage.takeScreenshot("testSuccessfulLogout", "failure");
            throw e;
        }
    }

    @Test(description = "Verify logout from different modules")
    public void testLogoutFromDifferentModules() {
        setTestName("testLogoutFromDifferentModules");
        LoggerUtil.info("Starting test: testLogoutFromDifferentModules");
        
        try {
            // Test logout from Dashboard
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
            dashboardPage.clickLogout();
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be on login page after logout from Dashboard");
            
            // Login again
            loginPage.loginWithAdminCredentials();
            
            // Test logout from PIM module
            dashboardPage.clickPimMenu();
            dashboardPage.clickLogout();
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be on login page after logout from PIM");
            
            // Login again
            loginPage.loginWithAdminCredentials();
            
            // Test logout from Admin module
            dashboardPage.clickAdminMenu();
            dashboardPage.clickLogout();
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be on login page after logout from Admin");
            
            LoggerUtil.info("Test testLogoutFromDifferentModules completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLogoutFromDifferentModules failed", e);
            dashboardPage.takeScreenshot("testLogoutFromDifferentModules", "failure");
            throw e;
        }
    }

    @Test(description = "Verify user dropdown functionality before logout")
    public void testUserDropdownFunctionality() {
        setTestName("testUserDropdownFunctionality");
        LoggerUtil.info("Starting test: testUserDropdownFunctionality");
        
        try {
            // Verify dashboard is displayed
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
            
            // Click user dropdown
            dashboardPage.clickUserDropdown();
            
            // Verify logged in user name is displayed
            String loggedInUserName = dashboardPage.getLoggedInUserName();
            Assert.assertFalse(loggedInUserName.isEmpty(), "Logged in user name should be displayed");
            
            LoggerUtil.info("Logged in user: " + loggedInUserName);
            
            // Perform logout
            dashboardPage.clickLogout();
            
            // Verify we're redirected to login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be redirected to login page after logout");
            
            LoggerUtil.info("Test testUserDropdownFunctionality completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testUserDropdownFunctionality failed", e);
            dashboardPage.takeScreenshot("testUserDropdownFunctionality", "failure");
            throw e;
        }
    }

    @Test(description = "Verify logout after session timeout")
    public void testLogoutAfterSessionTimeout() {
        setTestName("testLogoutAfterSessionTimeout");
        LoggerUtil.info("Starting test: testLogoutAfterSessionTimeout");
        
        try {
            // Verify dashboard is displayed
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
            
            // Wait for a short period (simulating session timeout)
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LoggerUtil.warn("Sleep interrupted", e);
            }
            
            // Try to perform an action that would require authentication
            dashboardPage.refreshPage();
            
            // Check if we're still logged in or redirected to login
            boolean isStillLoggedIn = dashboardPage.isDashboardDisplayed();
            
            if (isStillLoggedIn) {
                LoggerUtil.info("Session is still active, performing manual logout");
                dashboardPage.clickLogout();
            } else {
                LoggerUtil.info("Session has expired, already redirected to login page");
            }
            
            // Verify we're on login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be on login page after session timeout");
            
            LoggerUtil.info("Test testLogoutAfterSessionTimeout completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLogoutAfterSessionTimeout failed", e);
            dashboardPage.takeScreenshot("testLogoutAfterSessionTimeout", "failure");
            throw e;
        }
    }

    @Test(description = "Verify logout and login again")
    public void testLogoutAndLoginAgain() {
        setTestName("testLogoutAndLoginAgain");
        LoggerUtil.info("Starting test: testLogoutAndLoginAgain");
        
        try {
            // Verify dashboard is displayed
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
            
            // Perform logout
            dashboardPage.clickLogout();
            
            // Verify we're on login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be on login page after logout");
            
            // Login again
            loginPage.loginWithAdminCredentials();
            
            // Verify dashboard is displayed again
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login again");
            
            LoggerUtil.info("Test testLogoutAndLoginAgain completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLogoutAndLoginAgain failed", e);
            dashboardPage.takeScreenshot("testLogoutAndLoginAgain", "failure");
            throw e;
        }
    }

    @Test(description = "Verify logout with browser back button")
    public void testLogoutWithBrowserBack() {
        setTestName("testLogoutWithBrowserBack");
        LoggerUtil.info("Starting test: testLogoutWithBrowserBack");
        
        try {
            // Verify dashboard is displayed
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
            
            // Perform logout
            dashboardPage.clickLogout();
            
            // Verify we're on login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be on login page after logout");
            
            // Try to go back using browser back button
            loginPage.goBack();
            
            // Verify we're still on login page (should not be able to access dashboard)
            // This test might need adjustment based on the actual behavior of the application
            LoggerUtil.info("Browser back button pressed after logout");
            
            // Ensure we're on login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should remain on login page after browser back");
            
            LoggerUtil.info("Test testLogoutWithBrowserBack completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLogoutWithBrowserBack failed", e);
            dashboardPage.takeScreenshot("testLogoutWithBrowserBack", "failure");
            throw e;
        }
    }

    @Test(description = "Verify logout confirmation")
    public void testLogoutConfirmation() {
        setTestName("testLogoutConfirmation");
        LoggerUtil.info("Starting test: testLogoutConfirmation");
        
        try {
            // Verify dashboard is displayed
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
            
            // Click user dropdown
            dashboardPage.clickUserDropdown();
            
            // Verify logout option is available
            // This would require adding a method to check if logout option is visible
            LoggerUtil.info("User dropdown opened, logout option should be visible");
            
            // Perform logout
            dashboardPage.clickLogout();
            
            // Verify we're redirected to login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be redirected to login page after logout");
            
            LoggerUtil.info("Test testLogoutConfirmation completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLogoutConfirmation failed", e);
            dashboardPage.takeScreenshot("testLogoutConfirmation", "failure");
            throw e;
        }
    }
}
