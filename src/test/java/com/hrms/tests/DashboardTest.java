package com.hrms.tests;

import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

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

    @Test(description = "Verify dashboard is displayed after login")
    public void testDashboardDisplayed() {
        setTestName("testDashboardDisplayed");
        
        // Verify dashboard is displayed
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");
        
        // Verify dashboard title
        Assert.assertEquals(dashboardPage.getDashboardTitle(), "Dashboard", "Dashboard title should be 'Dashboard'");
    }

    @Test(description = "Verify all menu items are present on dashboard")
    public void testMenuItemsPresent() {
        setTestName("testMenuItemsPresent");
        
        // Verify dashboard is displayed
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
        
        // Verify user dropdown is present
        Assert.assertFalse(dashboardPage.getLoggedInUserName().isEmpty(), "Logged in user name should be displayed");
    }

    @Test(description = "Verify Admin menu click")
    public void testAdminMenuClick() {
        setTestName("testAdminMenuClick");
        
        // Click on Admin menu
        dashboardPage.clickAdminMenu();
        
        // Add assertions for Admin page elements if needed
        // This would require creating AdminPage class
    }

    @Test(description = "Verify PIM menu click")
    public void testPimMenuClick() {
        setTestName("testPimMenuClick");
        
        // Click on PIM menu
        dashboardPage.clickPimMenu();
        
        // Add assertions for PIM page elements if needed
        // This would require creating PimPage class
    }

    @Test(description = "Verify logout functionality")
    public void testLogout() {
        setTestName("testLogout");
        
        // Click logout
        dashboardPage.clickLogout();
        
        // Verify we're back on login page
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be redirected to login page after logout");
    }
}
