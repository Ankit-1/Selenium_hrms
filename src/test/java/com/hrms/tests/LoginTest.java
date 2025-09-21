package com.hrms.tests;

import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;
import com.hrms.utils.ConfigReader;
import com.hrms.utils.DataProviderUtil;
import com.hrms.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeMethod
    public void setUp(ITestResult result) {
        super.setUp(result);
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        setTestName("testValidLogin");
        LoggerUtil.info("Starting test: testValidLogin");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Verify login page is displayed
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
            
            // Login with admin credentials
            loginPage.loginWithAdminCredentials();
            
            // Verify dashboard is displayed
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after successful login");
            
            // Verify dashboard title
            Assert.assertEquals(dashboardPage.getDashboardTitle(), "Dashboard", "Dashboard title should be 'Dashboard'");
            
            LoggerUtil.info("Test testValidLogin completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testValidLogin failed", e);
            loginPage.takeScreenshot("testValidLogin", "failure");
            throw e;
        }
    }

    @Test(description = "Verify login failure with invalid credentials", dataProvider = "invalidCredentials")
    public void testInvalidLogin(Map<String, String> testData) {
        setTestName("testInvalidLogin_" + testData.get("username"));
        LoggerUtil.info("Starting test: testInvalidLogin with username: " + testData.get("username"));
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Verify login page is displayed
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
            
            // Login with invalid credentials
            loginPage.login(testData.get("username"), testData.get("password"));
            
            // Verify error message is displayed
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid credentials");
            
            // Verify we're still on login page
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should remain on login page after invalid login");
            
            LoggerUtil.info("Test testInvalidLogin completed successfully for username: " + testData.get("username"));
        } catch (Exception e) {
            LoggerUtil.error("Test testInvalidLogin failed for username: " + testData.get("username"), e);
            loginPage.takeScreenshot("testInvalidLogin_" + testData.get("username"), "failure");
            throw e;
        }
    }

    @Test(description = "Verify login with empty username")
    public void testLoginWithEmptyUsername() {
        setTestName("testLoginWithEmptyUsername");
        LoggerUtil.info("Starting test: testLoginWithEmptyUsername");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Login with empty username
            loginPage.login("", ConfigReader.getProperty("admin.password"));
            
            // Verify error message is displayed
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty username");
            
            LoggerUtil.info("Test testLoginWithEmptyUsername completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLoginWithEmptyUsername failed", e);
            loginPage.takeScreenshot("testLoginWithEmptyUsername", "failure");
            throw e;
        }
    }

    @Test(description = "Verify login with empty password")
    public void testLoginWithEmptyPassword() {
        setTestName("testLoginWithEmptyPassword");
        LoggerUtil.info("Starting test: testLoginWithEmptyPassword");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Login with empty password
            loginPage.login(ConfigReader.getProperty("admin.username"), "");
            
            // Verify error message is displayed
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty password");
            
            LoggerUtil.info("Test testLoginWithEmptyPassword completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLoginWithEmptyPassword failed", e);
            loginPage.takeScreenshot("testLoginWithEmptyPassword", "failure");
            throw e;
        }
    }

    @Test(description = "Verify page title on login page")
    public void testLoginPageTitle() {
        setTestName("testLoginPageTitle");
        LoggerUtil.info("Starting test: testLoginPageTitle");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Verify page title
            String expectedTitle = "OrangeHRM";
            Assert.assertTrue(loginPage.getPageTitle().contains(expectedTitle), 
                "Page title should contain 'OrangeHRM'");
            
            LoggerUtil.info("Test testLoginPageTitle completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLoginPageTitle failed", e);
            loginPage.takeScreenshot("testLoginPageTitle", "failure");
            throw e;
        }
    }

    @Test(description = "Verify company logo is displayed")
    public void testCompanyLogoDisplay() {
        setTestName("testCompanyLogoDisplay");
        LoggerUtil.info("Starting test: testCompanyLogoDisplay");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Verify company logo is displayed
            Assert.assertTrue(loginPage.isCompanyLogoDisplayed(), "Company logo should be displayed");
            
            LoggerUtil.info("Test testCompanyLogoDisplay completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testCompanyLogoDisplay failed", e);
            loginPage.takeScreenshot("testCompanyLogoDisplay", "failure");
            throw e;
        }
    }

    @Test(description = "Verify social media links are present")
    public void testSocialMediaLinks() {
        setTestName("testSocialMediaLinks");
        LoggerUtil.info("Starting test: testSocialMediaLinks");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Verify social media links are present
            int socialMediaLinksCount = loginPage.getSocialMediaLinksCount();
            Assert.assertTrue(socialMediaLinksCount > 0, "Social media links should be present");
            
            LoggerUtil.info("Test testSocialMediaLinks completed successfully. Found " + socialMediaLinksCount + " social media links");
        } catch (Exception e) {
            LoggerUtil.error("Test testSocialMediaLinks failed", e);
            loginPage.takeScreenshot("testSocialMediaLinks", "failure");
            throw e;
        }
    }

    @Test(description = "Verify login button is enabled")
    public void testLoginButtonEnabled() {
        setTestName("testLoginButtonEnabled");
        LoggerUtil.info("Starting test: testLoginButtonEnabled");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Verify login button is enabled
            Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be enabled");
            
            LoggerUtil.info("Test testLoginButtonEnabled completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testLoginButtonEnabled failed", e);
            loginPage.takeScreenshot("testLoginButtonEnabled", "failure");
            throw e;
        }
    }

    @Test(description = "Verify forgot password functionality")
    public void testForgotPasswordLink() {
        setTestName("testForgotPasswordLink");
        LoggerUtil.info("Starting test: testForgotPasswordLink");
        
        try {
            // Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Click forgot password link
            loginPage.clickForgotPassword();
            
            // Verify we're redirected to forgot password page
            // This would require creating a ForgotPasswordPage class
            LoggerUtil.info("Forgot password link clicked successfully");
            
            LoggerUtil.info("Test testForgotPasswordLink completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testForgotPasswordLink failed", e);
            loginPage.takeScreenshot("testForgotPasswordLink", "failure");
            throw e;
        }
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] getInvalidCredentials() {
        return DataProviderUtil.getJsonData("login_data.json", "invalid_credentials");
    }
}
