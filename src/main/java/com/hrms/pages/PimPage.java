package com.hrms.pages;

import com.hrms.utils.ConfigReader;
import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class PimPage extends BasePage {

    // Navigation elements
    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement addEmployeeLink;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListLink;

    // Add Employee form elements
    @FindBy(name = "firstName")
    private WebElement firstNameField;

    @FindBy(name = "middleName")
    private WebElement middleNameField;

    @FindBy(name = "lastName")
    private WebElement lastNameField;

    @FindBy(xpath = "//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']")
    private WebElement employeeIdField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[@type='button' and text()='Cancel']")
    private WebElement cancelButton;

    // Photo upload
    @FindBy(xpath = "//div[@class='employee-image-wrapper']//img")
    private WebElement photoUploadArea;

    @FindBy(xpath = "//input[@type='file']")
    private WebElement photoUploadInput;

    // Search elements
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeNameSearchField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[@type='button' and text()='Reset']")
    private WebElement resetButton;

    // Search results
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']")
    private List<WebElement> searchResults;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[2]")
    private List<WebElement> employeeNames;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[3]")
    private List<WebElement> employeeIds;

    // Edit employee elements
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row'][1]//div[@class='oxd-table-cell-actions']//button[2]")
    private WebElement editButton;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row'][1]//div[@class='oxd-table-cell-actions']//button[1]")
    private WebElement deleteButton;

    // Job details
    @FindBy(xpath = "//a[text()='Job']")
    private WebElement jobTab;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement jobTitleDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='Software Engineer']")
    private WebElement softwareEngineerOption;

    // Contact details
    @FindBy(xpath = "//a[text()='Contact Details']")
    private WebElement contactDetailsTab;

    @FindBy(xpath = "//label[text()='Email']/following::input[1]")
    private WebElement emailField;

    @FindBy(xpath = "//label[text()='Mobile']/following::input[1]")
    private WebElement mobileField;

    // Error messages
    @FindBy(xpath = "//div[@class='oxd-alert-content oxd-alert-content--error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message']")
    private WebElement fieldErrorMessage;

    // Success messages
    @FindBy(xpath = "//div[@class='oxd-toast-content oxd-toast-content--success']")
    private WebElement successMessage;

    public PimPage() {
        super();
    }

    public void navigateToPimPage() {
        clickElement(pimMenu);
        LoggerUtil.info("Navigated to PIM page");
    }

    public void clickAddEmployee() {
        clickElement(addEmployeeLink);
        LoggerUtil.info("Clicked Add Employee link");
    }

    public void clickEmployeeList() {
        clickElement(employeeListLink);
        LoggerUtil.info("Clicked Employee List link");
    }

    public void addEmployee(String firstName, String lastName, String middleName, String employeeId) {
        LoggerUtil.info("Adding employee: " + firstName + " " + lastName);
        
        sendKeysToElement(firstNameField, firstName);
        sendKeysToElement(lastNameField, lastName);
        
        if (middleName != null && !middleName.isEmpty()) {
            sendKeysToElement(middleNameField, middleName);
        }
        
        if (employeeId != null && !employeeId.isEmpty()) {
            sendKeysToElement(employeeIdField, employeeId);
        }
        
        clickElement(saveButton);
        LoggerUtil.info("Employee details submitted");
    }

    public void addEmployeeWithPhoto(String firstName, String lastName, String photoPath) {
        LoggerUtil.info("Adding employee with photo: " + firstName + " " + lastName);
        
        sendKeysToElement(firstNameField, firstName);
        sendKeysToElement(lastNameField, lastName);
        
        if (photoPath != null && !photoPath.isEmpty()) {
            uploadPhoto(photoPath);
        }
        
        clickElement(saveButton);
        LoggerUtil.info("Employee with photo submitted");
    }

    public void uploadPhoto(String photoPath) {
        try {
            clickElement(photoUploadArea);
            photoUploadInput.sendKeys(photoPath);
            LoggerUtil.info("Photo uploaded: " + photoPath);
        } catch (Exception e) {
            LoggerUtil.error("Failed to upload photo: " + photoPath, e);
            throw e;
        }
    }

    public void searchEmployee(String employeeName) {
        LoggerUtil.info("Searching for employee: " + employeeName);
        sendKeysToElement(employeeNameSearchField, employeeName);
        clickElement(searchButton);
    }

    public void searchEmployeeById(String employeeId) {
        LoggerUtil.info("Searching for employee by ID: " + employeeId);
        // Implementation for searching by employee ID
        clickElement(searchButton);
    }

    public boolean isEmployeeFound(String employeeName) {
        try {
            waitForElementToBeVisible(employeeNameSearchField);
            for (WebElement nameElement : employeeNames) {
                if (nameElement.getText().contains(employeeName)) {
                    LoggerUtil.info("Employee found: " + employeeName);
                    return true;
                }
            }
            LoggerUtil.info("Employee not found: " + employeeName);
            return false;
        } catch (Exception e) {
            LoggerUtil.error("Error searching for employee: " + employeeName, e);
            return false;
        }
    }

    public void editEmployee() {
        clickElement(editButton);
        LoggerUtil.info("Clicked edit button for first employee");
    }

    public void updateJobTitle(String jobTitle) {
        clickElement(jobTab);
        clickElement(jobTitleDropdown);
        
        // Select job title based on the provided parameter
        if ("Software Engineer".equals(jobTitle)) {
            clickElement(softwareEngineerOption);
        }
        
        clickElement(saveButton);
        LoggerUtil.info("Updated job title to: " + jobTitle);
    }

    public void updateContactDetails(String email, String mobile) {
        clickElement(contactDetailsTab);
        
        if (email != null && !email.isEmpty()) {
            sendKeysToElement(emailField, email);
        }
        
        if (mobile != null && !mobile.isEmpty()) {
            sendKeysToElement(mobileField, mobile);
        }
        
        clickElement(saveButton);
        LoggerUtil.info("Updated contact details - Email: " + email + ", Mobile: " + mobile);
    }

    public void deleteEmployee() {
        clickElement(deleteButton);
        handleAlert(true); // Accept confirmation dialog
        LoggerUtil.info("Deleted employee");
    }

    public void resetSearch() {
        clickElement(resetButton);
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

    public int getSearchResultsCount() {
        try {
            return searchResults.size();
        } catch (Exception e) {
            LoggerUtil.warn("Error getting search results count", e);
            return 0;
        }
    }

    public void clearSearchFields() {
        employeeNameSearchField.clear();
        LoggerUtil.info("Cleared search fields");
    }

    public boolean isPimPageDisplayed() {
        try {
            return isElementDisplayed(pimMenu) && isElementDisplayed(addEmployeeLink);
        } catch (Exception e) {
            return false;
        }
    }
}
