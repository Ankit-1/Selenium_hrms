package com.hrms.tests;

import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;
import com.hrms.pages.PimPage;
import com.hrms.utils.DataProviderUtil;
import com.hrms.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class PimTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PimPage pimPage;

    @BeforeMethod
    public void setUp(ITestResult result) {
        super.setUp(result);
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        pimPage = new PimPage();
        
        // Login before each test
        loginPage.navigateToLoginPage();
        loginPage.loginWithAdminCredentials();
    }

    @Test(description = "Verify PIM page navigation")
    public void testPimPageNavigation() {
        setTestName("testPimPageNavigation");
        LoggerUtil.info("Starting test: testPimPageNavigation");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Verify PIM page is displayed
            Assert.assertTrue(pimPage.isPimPageDisplayed(), "PIM page should be displayed");
            
            LoggerUtil.info("Test testPimPageNavigation completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testPimPageNavigation failed", e);
            pimPage.takeScreenshot("testPimPageNavigation", "failure");
            throw e;
        }
    }

    @Test(description = "Add employee with valid data", dataProvider = "validEmployees")
    public void testAddEmployee(Map<String, String> employeeData) {
        setTestName("testAddEmployee_" + employeeData.get("firstName"));
        LoggerUtil.info("Starting test: testAddEmployee for " + employeeData.get("firstName") + " " + employeeData.get("lastName"));
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Add Employee
            pimPage.clickAddEmployee();
            
            // Add employee
            pimPage.addEmployee(
                employeeData.get("firstName"),
                employeeData.get("lastName"),
                employeeData.get("middleName"),
                employeeData.get("employeeId")
            );
            
            // Verify success message
            Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Success message should be displayed after adding employee");
            
            LoggerUtil.info("Test testAddEmployee completed successfully for " + employeeData.get("firstName"));
        } catch (Exception e) {
            LoggerUtil.error("Test testAddEmployee failed for " + employeeData.get("firstName"), e);
            pimPage.takeScreenshot("testAddEmployee_" + employeeData.get("firstName"), "failure");
            throw e;
        }
    }

    @Test(description = "Add employee with photo")
    public void testAddEmployeeWithPhoto() {
        setTestName("testAddEmployeeWithPhoto");
        LoggerUtil.info("Starting test: testAddEmployeeWithPhoto");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Add Employee
            pimPage.clickAddEmployee();
            
            // Add employee with photo (photo path would need to be provided)
            pimPage.addEmployeeWithPhoto("John", "Doe", "src/test/resources/testdata/sample-photo.jpg");
            
            // Verify success message
            Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Success message should be displayed after adding employee with photo");
            
            LoggerUtil.info("Test testAddEmployeeWithPhoto completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testAddEmployeeWithPhoto failed", e);
            pimPage.takeScreenshot("testAddEmployeeWithPhoto", "failure");
            throw e;
        }
    }

    @Test(description = "Add employee with invalid data", dataProvider = "invalidEmployees")
    public void testAddEmployeeWithInvalidData(Map<String, String> employeeData) {
        setTestName("testAddEmployeeWithInvalidData_" + employeeData.get("firstName"));
        LoggerUtil.info("Starting test: testAddEmployeeWithInvalidData for " + employeeData.get("firstName"));
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Add Employee
            pimPage.clickAddEmployee();
            
            // Add employee with invalid data
            pimPage.addEmployee(
                employeeData.get("firstName"),
                employeeData.get("lastName"),
                null,
                null
            );
            
            // Verify error message is displayed
            Assert.assertTrue(pimPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid employee data");
            
            // Verify specific error message
            String errorMessage = pimPage.getErrorMessage();
            Assert.assertTrue(errorMessage.contains(employeeData.get("expectedError")), 
                "Error message should contain: " + employeeData.get("expectedError"));
            
            LoggerUtil.info("Test testAddEmployeeWithInvalidData completed successfully for " + employeeData.get("firstName"));
        } catch (Exception e) {
            LoggerUtil.error("Test testAddEmployeeWithInvalidData failed for " + employeeData.get("firstName"), e);
            pimPage.takeScreenshot("testAddEmployeeWithInvalidData_" + employeeData.get("firstName"), "failure");
            throw e;
        }
    }

    @Test(description = "Search employee by name")
    public void testSearchEmployee() {
        setTestName("testSearchEmployee");
        LoggerUtil.info("Starting test: testSearchEmployee");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Employee List
            pimPage.clickEmployeeList();
            
            // Search for employee
            pimPage.searchEmployee("John");
            
            // Verify employee is found
            Assert.assertTrue(pimPage.isEmployeeFound("John"), "Employee should be found in search results");
            
            LoggerUtil.info("Test testSearchEmployee completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testSearchEmployee failed", e);
            pimPage.takeScreenshot("testSearchEmployee", "failure");
            throw e;
        }
    }

    @Test(description = "Update employee job title")
    public void testUpdateEmployeeJobTitle() {
        setTestName("testUpdateEmployeeJobTitle");
        LoggerUtil.info("Starting test: testUpdateEmployeeJobTitle");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Employee List
            pimPage.clickEmployeeList();
            
            // Search for employee
            pimPage.searchEmployee("John");
            
            // Edit employee
            pimPage.editEmployee();
            
            // Update job title
            pimPage.updateJobTitle("Software Engineer");
            
            // Verify success message
            Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Success message should be displayed after updating job title");
            
            LoggerUtil.info("Test testUpdateEmployeeJobTitle completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testUpdateEmployeeJobTitle failed", e);
            pimPage.takeScreenshot("testUpdateEmployeeJobTitle", "failure");
            throw e;
        }
    }

    @Test(description = "Update employee contact details")
    public void testUpdateEmployeeContactDetails() {
        setTestName("testUpdateEmployeeContactDetails");
        LoggerUtil.info("Starting test: testUpdateEmployeeContactDetails");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Employee List
            pimPage.clickEmployeeList();
            
            // Search for employee
            pimPage.searchEmployee("John");
            
            // Edit employee
            pimPage.editEmployee();
            
            // Update contact details
            pimPage.updateContactDetails("john.doe@example.com", "1234567890");
            
            // Verify success message
            Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Success message should be displayed after updating contact details");
            
            LoggerUtil.info("Test testUpdateEmployeeContactDetails completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testUpdateEmployeeContactDetails failed", e);
            pimPage.takeScreenshot("testUpdateEmployeeContactDetails", "failure");
            throw e;
        }
    }

    @Test(description = "Delete employee")
    public void testDeleteEmployee() {
        setTestName("testDeleteEmployee");
        LoggerUtil.info("Starting test: testDeleteEmployee");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Employee List
            pimPage.clickEmployeeList();
            
            // Search for employee
            pimPage.searchEmployee("John");
            
            // Delete employee
            pimPage.deleteEmployee();
            
            // Verify success message
            Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Success message should be displayed after deleting employee");
            
            LoggerUtil.info("Test testDeleteEmployee completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testDeleteEmployee failed", e);
            pimPage.takeScreenshot("testDeleteEmployee", "failure");
            throw e;
        }
    }

    @Test(description = "Reset search criteria")
    public void testResetSearch() {
        setTestName("testResetSearch");
        LoggerUtil.info("Starting test: testResetSearch");
        
        try {
            // Navigate to PIM page
            pimPage.navigateToPimPage();
            
            // Click Employee List
            pimPage.clickEmployeeList();
            
            // Search for employee
            pimPage.searchEmployee("John");
            
            // Reset search
            pimPage.resetSearch();
            
            // Verify search fields are cleared
            // This would require adding a method to check if search fields are empty
            LoggerUtil.info("Search criteria reset successfully");
            
            LoggerUtil.info("Test testResetSearch completed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Test testResetSearch failed", e);
            pimPage.takeScreenshot("testResetSearch", "failure");
            throw e;
        }
    }

    @DataProvider(name = "validEmployees")
    public Object[][] getValidEmployees() {
        return DataProviderUtil.getJsonData("employee_data.json", "valid_employees");
    }

    @DataProvider(name = "invalidEmployees")
    public Object[][] getInvalidEmployees() {
        return DataProviderUtil.getJsonData("employee_data.json", "invalid_employees");
    }
}
