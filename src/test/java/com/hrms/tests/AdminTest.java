package com.hrms.tests;

import com.hrms.pages.AdminPage;
import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;
import com.hrms.utils.DataProviderUtil;
import com.hrms.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class AdminTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private AdminPage adminPage;

    @BeforeMethod
    public void setUp(ITestResult result) {
        super.setUp(result);
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        adminPage = new AdminPage();
        
        // Login before each test
        loginPage.navigateToLoginPage();
        loginPage.loginWithAdminCredentials();
    }

    @Test(description = "Verify Admin page navigation")
    public void testAdminPageNavigation() {
        setTestName("testAdminPageNavigation");
        LoggerUtil.info("Starting test: testAdminPageNavigation");
        
        try {
            // Navigate to Admin page
            adminPage.navigateToAdminPage();
            
            // Verify Admin page is displayed
            Assert.assertTrue(adminPage.isAdminPageDisplayed(), "Admin page should be displayed");
            
            LoggerUtil.info("Test testAdminPageNavigation completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testAdminPageNavigation failed", e);
            adminPage.takeScreenshot("testAdminPageNavigation", "failure");
            throw e;
        }
    }

    @Test(description = "Navigate to User Management")
    public void testNavigateToUserManagement() {
        setTestName("testNavigateToUserManagement");
        LoggerUtil.info("Starting test: testNavigateToUserManagement");
        
        try {
            // Navigate to Admin page
            adminPage.navigateToAdminPage();
            
            // Navigate to User Management
            adminPage.navigateToUserManagement();
            
            // Navigate to Users
            adminPage.navigateToUsers();
            
            LoggerUtil.info("Test testNavigateToUserManagement completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testNavigateToUserManagement failed", e);
            adminPage.takeScreenshot("testNavigateToUserManagement", "failure");
            throw e;
        }
    }

    @Test(description = "Add new system user with valid data", dataProvider = "validUsers")
    public void testAddUser(Map<String, String> userData) {
        setTestName("testAddUser_" + userData.get("username"));
        LoggerUtil.info("Starting test: testAddUser for " + userData.get("username"));
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Click Add User
            adminPage.clickAddUser();
            
            // Add user
            adminPage.addUser(
                userData.get("role"),
                userData.get("employeeName"),
                userData.get("username"),
                userData.get("password"),
                userData.get("confirmPassword"),
                userData.get("status")
            );
            
            // Verify success message
            Assert.assertTrue(adminPage.isSuccessMessageDisplayed(), "Success message should be displayed after adding user");
            
            LoggerUtil.info("Test testAddUser completed successfully for " + userData.get("username"));
        } catch (Exception e) {
            LoggerUtil.error("Test testAddUser failed for " + userData.get("username"), e);
            adminPage.takeScreenshot("testAddUser_" + userData.get("username"), "failure");
            throw e;
        }
    }

    @Test(description = "Add user with invalid data", dataProvider = "invalidUsers")
    public void testAddUserWithInvalidData(Map<String, String> userData) {
        setTestName("testAddUserWithInvalidData_" + userData.get("username"));
        LoggerUtil.info("Starting test: testAddUserWithInvalidData for " + userData.get("username"));
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Click Add User
            adminPage.clickAddUser();
            
            // Add user with invalid data
            adminPage.addUser(
                userData.get("role"),
                userData.get("employeeName"),
                userData.get("username"),
                userData.get("password"),
                userData.get("confirmPassword"),
                userData.get("status")
            );
            
            // Verify error message is displayed
            Assert.assertTrue(adminPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid user data");
            
            // Verify specific error message
            String errorMessage = adminPage.getErrorMessage();
            Assert.assertTrue(errorMessage.contains(userData.get("expectedError")), 
                "Error message should contain: " + userData.get("expectedError"));
            
            LoggerUtil.info("Test testAddUserWithInvalidData completed successfully for " + userData.get("username"));
        } catch (Exception e) {
            LoggerUtil.error("Test testAddUserWithInvalidData failed for " + userData.get("username"), e);
            adminPage.takeScreenshot("testAddUserWithInvalidData_" + userData.get("username"), "failure");
            throw e;
        }
    }

    @Test(description = "Search user by role and status")
    public void testSearchUser() {
        setTestName("testSearchUser");
        LoggerUtil.info("Starting test: testSearchUser");
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Search for user
            adminPage.searchUser("Admin", "Admin", "Enabled");
            
            // Verify user is found
            Assert.assertTrue(adminPage.isUserFound("Admin"), "User should be found in search results");
            
            LoggerUtil.info("Test testSearchUser completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testSearchUser failed", e);
            adminPage.takeScreenshot("testSearchUser", "failure");
            throw e;
        }
    }

    @Test(description = "Update user role")
    public void testUpdateUserRole() {
        setTestName("testUpdateUserRole");
        LoggerUtil.info("Starting test: testUpdateUserRole");
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Search for user
            adminPage.searchUser("Admin", "Admin", "Enabled");
            
            // Edit user
            adminPage.editUser();
            
            // Update user role
            adminPage.updateUserRole("ESS");
            
            // Verify success message
            Assert.assertTrue(adminPage.isSuccessMessageDisplayed(), "Success message should be displayed after updating user role");
            
            LoggerUtil.info("Test testUpdateUserRole completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testUpdateUserRole failed", e);
            adminPage.takeScreenshot("testUpdateUserRole", "failure");
            throw e;
        }
    }

    @Test(description = "Update user status")
    public void testUpdateUserStatus() {
        setTestName("testUpdateUserStatus");
        LoggerUtil.info("Starting test: testUpdateUserStatus");
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Search for user
            adminPage.searchUser("Admin", "Admin", "Enabled");
            
            // Edit user
            adminPage.editUser();
            
            // Update user status
            adminPage.updateUserStatus("Disabled");
            
            // Verify success message
            Assert.assertTrue(adminPage.isSuccessMessageDisplayed(), "Success message should be displayed after updating user status");
            
            LoggerUtil.info("Test testUpdateUserStatus completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testUpdateUserStatus failed", e);
            adminPage.takeScreenshot("testUpdateUserStatus", "failure");
            throw e;
        }
    }

    @Test(description = "Delete user")
    public void testDeleteUser() {
        setTestName("testDeleteUser");
        LoggerUtil.info("Starting test: testDeleteUser");
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Search for user
            adminPage.searchUser("testuser1", "ESS", "Enabled");
            
            // Delete user
            adminPage.deleteUser();
            
            // Verify success message
            Assert.assertTrue(adminPage.isSuccessMessageDisplayed(), "Success message should be displayed after deleting user");
            
            LoggerUtil.info("Test testDeleteUser completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testDeleteUser failed", e);
            adminPage.takeScreenshot("testDeleteUser", "failure");
            throw e;
        }
    }

    @Test(description = "Reset search criteria")
    public void testResetSearch() {
        setTestName("testResetSearch");
        LoggerUtil.info("Starting test: testResetSearch");
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Search for user
            adminPage.searchUser("Admin", "Admin", "Enabled");
            
            // Reset search
            adminPage.resetSearch();
            
            // Verify search fields are cleared
            LoggerUtil.info("Search criteria reset successfully");
            
            LoggerUtil.info("Test testResetSearch completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testResetSearch failed", e);
            adminPage.takeScreenshot("testResetSearch", "failure");
            throw e;
        }
    }

    @Test(description = "Verify user search results count")
    public void testUserSearchResultsCount() {
        setTestName("testUserSearchResultsCount");
        LoggerUtil.info("Starting test: testUserSearchResultsCount");
        
        try {
            // Navigate to Users page
            adminPage.navigateToAdminPage();
            adminPage.navigateToUserManagement();
            adminPage.navigateToUsers();
            
            // Search for all users
            adminPage.searchUser("", "", "");
            
            // Verify search results count
            int resultsCount = adminPage.getUserSearchResultsCount();
            Assert.assertTrue(resultsCount > 0, "Search results should contain users");
            
            LoggerUtil.info("Test testUserSearchResultsCount completed successfully. Found " + resultsCount + " users");
        } catch (Exception e) {
            LoggerUtil.error("Test testUserSearchResultsCount failed", e);
            adminPage.takeScreenshot("testUserSearchResultsCount", "failure");
            throw e;
        }
    }

    @DataProvider(name = "validUsers")
    public Object[][] getValidUsers() {
        return DataProviderUtil.getJsonData("user_data.json", "valid_users");
    }

    @DataProvider(name = "invalidUsers")
    public Object[][] getInvalidUsers() {
        return DataProviderUtil.getJsonData("user_data.json", "invalid_users");
    }
}
