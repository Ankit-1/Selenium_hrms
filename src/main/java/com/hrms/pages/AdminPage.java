package com.hrms.pages;

import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AdminPage extends BasePage {

    // Navigation elements
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//a[text()='User Management']")
    private WebElement userManagementMenu;

    @FindBy(xpath = "//a[text()='Users']")
    private WebElement usersLink;

    // Add User elements
    @FindBy(xpath = "//button[@type='button' and text()=' Add ']")
    private WebElement addUserButton;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='Admin']")
    private WebElement adminRoleOption;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='ESS']")
    private WebElement essRoleOption;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeNameField;

    @FindBy(xpath = "//div[@class='oxd-autocomplete-dropdown --positon-bottom']//span")
    private List<WebElement> employeeNameSuggestions;

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement usernameField;

    @FindBy(xpath = "//label[text()='Password']/following::input[1]")
    private WebElement passwordField;

    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[1]")
    private WebElement confirmPasswordField;

    @FindBy(xpath = "//div[@class='oxd-switch-wrapper']//span")
    private WebElement statusToggle;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveUserButton;

    @FindBy(xpath = "//button[@type='button' and text()='Cancel']")
    private WebElement cancelUserButton;

    // Search elements
    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement searchUsernameField;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement searchUserRoleDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement searchStatusDropdown;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[@type='button' and text()='Reset']")
    private WebElement resetSearchButton;

    // Search results
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']")
    private List<WebElement> userSearchResults;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[2]")
    private List<WebElement> usernames;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[3]")
    private List<WebElement> userRoles;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[5]")
    private List<WebElement> userStatuses;

    // Edit/Delete user elements
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row'][1]//div[@class='oxd-table-cell-actions']//button[2]")
    private WebElement editUserButton;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row'][1]//div[@class='oxd-table-cell-actions']//button[1]")
    private WebElement deleteUserButton;

    // Error messages
    @FindBy(xpath = "//div[@class='oxd-alert-content oxd-alert-content--error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message']")
    private WebElement fieldErrorMessage;

    // Success messages
    @FindBy(xpath = "//div[@class='oxd-toast-content oxd-toast-content--success']")
    private WebElement successMessage;

    public AdminPage() {
        super();
    }

    public void navigateToAdminPage() {
        clickElement(adminMenu);
        LoggerUtil.info("Navigated to Admin page");
    }

    public void navigateToUserManagement() {
        clickElement(userManagementMenu);
        LoggerUtil.info("Navigated to User Management");
    }

    public void navigateToUsers() {
        clickElement(usersLink);
        LoggerUtil.info("Navigated to Users page");
    }

    public void clickAddUser() {
        clickElement(addUserButton);
        LoggerUtil.info("Clicked Add User button");
    }

    public void addUser(String userRole, String employeeName, String username, String password, String confirmPassword, String status) {
        LoggerUtil.info("Adding user: " + username);
        
        // Select user role
        selectUserRole(userRole);
        
        // Select employee
        selectEmployee(employeeName);
        
        // Enter user details
        sendKeysToElement(usernameField, username);
        sendKeysToElement(passwordField, password);
        sendKeysToElement(confirmPasswordField, confirmPassword);
        
        // Set status
        if ("Enabled".equals(status)) {
            if (!isStatusEnabled()) {
                clickElement(statusToggle);
            }
        } else {
            if (isStatusEnabled()) {
                clickElement(statusToggle);
            }
        }
        
        clickElement(saveUserButton);
        LoggerUtil.info("User details submitted");
    }

    public void selectUserRole(String role) {
        clickElement(userRoleDropdown);
        
        if ("Admin".equals(role)) {
            clickElement(adminRoleOption);
        } else if ("ESS".equals(role)) {
            clickElement(essRoleOption);
        }
        
        LoggerUtil.info("Selected user role: " + role);
    }

    public void selectEmployee(String employeeName) {
        sendKeysToElement(employeeNameField, employeeName);
        
        // Wait for suggestions and select the first one
        try {
            waitForElementToBeVisible(employeeNameSuggestions.get(0));
            clickElement(employeeNameSuggestions.get(0));
            LoggerUtil.info("Selected employee: " + employeeName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to select employee: " + employeeName, e);
            throw e;
        }
    }

    public void searchUser(String username, String userRole, String status) {
        LoggerUtil.info("Searching for user: " + username);
        
        if (username != null && !username.isEmpty()) {
            sendKeysToElement(searchUsernameField, username);
        }
        
        if (userRole != null && !userRole.isEmpty()) {
            selectSearchUserRole(userRole);
        }
        
        if (status != null && !status.isEmpty()) {
            selectSearchStatus(status);
        }
        
        clickElement(searchButton);
    }

    public void selectSearchUserRole(String role) {
        clickElement(searchUserRoleDropdown);
        
        if ("Admin".equals(role)) {
            clickElement(adminRoleOption);
        } else if ("ESS".equals(role)) {
            clickElement(essRoleOption);
        }
        
        LoggerUtil.info("Selected search user role: " + role);
    }

    public void selectSearchStatus(String status) {
        clickElement(searchStatusDropdown);
        
        if ("Enabled".equals(status)) {
            // Select enabled option
        } else if ("Disabled".equals(status)) {
            // Select disabled option
        }
        
        LoggerUtil.info("Selected search status: " + status);
    }

    public boolean isUserFound(String username) {
        try {
            waitForElementToBeVisible(searchUsernameField);
            for (WebElement usernameElement : usernames) {
                if (usernameElement.getText().contains(username)) {
                    LoggerUtil.info("User found: " + username);
                    return true;
                }
            }
            LoggerUtil.info("User not found: " + username);
            return false;
        } catch (Exception e) {
            LoggerUtil.error("Error searching for user: " + username, e);
            return false;
        }
    }

    public void editUser() {
        clickElement(editUserButton);
        LoggerUtil.info("Clicked edit button for first user");
    }

    public void updateUserRole(String newRole) {
        selectUserRole(newRole);
        clickElement(saveUserButton);
        LoggerUtil.info("Updated user role to: " + newRole);
    }

    public void updateUserStatus(String newStatus) {
        if ("Enabled".equals(newStatus)) {
            if (!isStatusEnabled()) {
                clickElement(statusToggle);
            }
        } else {
            if (isStatusEnabled()) {
                clickElement(statusToggle);
            }
        }
        
        clickElement(saveUserButton);
        LoggerUtil.info("Updated user status to: " + newStatus);
    }

    public void deleteUser() {
        clickElement(deleteUserButton);
        handleAlert(true); // Accept confirmation dialog
        LoggerUtil.info("Deleted user");
    }

    public void resetSearch() {
        clickElement(resetSearchButton);
        LoggerUtil.info("Reset search criteria");
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return isElementDisplayed(errorMessage) || isElementDisplayed(fieldErrorMessage);
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        if (isElementDisplayed(errorMessage)) {
            return getElementText(errorMessage);
        } else if (isElementDisplayed(fieldErrorMessage)) {
            return getElementText(fieldErrorMessage);
        }
        return "";
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return isElementDisplayed(successMessage);
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessage() {
        if (isSuccessMessageDisplayed()) {
            return getElementText(successMessage);
        }
        return "";
    }

    public int getUserSearchResultsCount() {
        try {
            return userSearchResults.size();
        } catch (Exception e) {
            LoggerUtil.warn("Error getting user search results count", e);
            return 0;
        }
    }

    public boolean isStatusEnabled() {
        try {
            String classAttribute = statusToggle.getAttribute("class");
            return classAttribute.contains("oxd-switch-input--checked");
        } catch (Exception e) {
            LoggerUtil.warn("Error checking status toggle", e);
            return false;
        }
    }

    public void clearSearchFields() {
        searchUsernameField.clear();
        LoggerUtil.info("Cleared search fields");
    }

    public boolean isAdminPageDisplayed() {
        try {
            return isElementDisplayed(adminMenu) && isElementDisplayed(userManagementMenu);
        } catch (Exception e) {
            return false;
        }
    }
}
