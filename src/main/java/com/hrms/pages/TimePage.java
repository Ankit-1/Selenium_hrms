package com.hrms.pages;

import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class TimePage extends BasePage {

    // Navigation elements
    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//a[text()='Timesheets']")
    private WebElement timesheetsMenu;

    @FindBy(xpath = "//a[text()='My Timesheets']")
    private WebElement myTimesheetsLink;

    @FindBy(xpath = "//a[text()='Employee Timesheets']")
    private WebElement employeeTimesheetsLink;

    @FindBy(xpath = "//a[text()='Reports']")
    private WebElement reportsLink;

    @FindBy(xpath = "//a[text()='Project Info']")
    private WebElement projectInfoLink;

    // Timesheet elements
    @FindBy(xpath = "//button[@type='button' and text()=' Create ']")
    private WebElement createTimesheetButton;

    @FindBy(xpath = "//button[@type='button' and text()=' Edit ']")
    private WebElement editTimesheetButton;

    @FindBy(xpath = "//button[@type='button' and text()=' Submit ']")
    private WebElement submitTimesheetButton;

    @FindBy(xpath = "//button[@type='button' and text()=' Reset ']")
    private WebElement resetTimesheetButton;

    // Project and Activity selection
    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement projectDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='OrangeHRM']")
    private WebElement orangeHRMProjectOption;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement activityDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='Requirement Gathering']")
    private WebElement requirementGatheringOption;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='Development']")
    private WebElement developmentOption;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='Testing']")
    private WebElement testingOption;

    // Time entry fields for each day
    @FindBy(xpath = "//input[@placeholder='0.00']")
    private List<WebElement> timeEntryFields;

    @FindBy(xpath = "//input[@placeholder='0.00'][1]") // Monday
    private WebElement mondayTimeField;

    @FindBy(xpath = "//input[@placeholder='0.00'][2]") // Tuesday
    private WebElement tuesdayTimeField;

    @FindBy(xpath = "//input[@placeholder='0.00'][3]") // Wednesday
    private WebElement wednesdayTimeField;

    @FindBy(xpath = "//input[@placeholder='0.00'][4]") // Thursday
    private WebElement thursdayTimeField;

    @FindBy(xpath = "//input[@placeholder='0.00'][5]") // Friday
    private WebElement fridayTimeField;

    @FindBy(xpath = "//input[@placeholder='0.00'][6]") // Saturday
    private WebElement saturdayTimeField;

    @FindBy(xpath = "//input[@placeholder='0.00'][7]") // Sunday
    private WebElement sundayTimeField;

    // Comment fields for each day
    @FindBy(xpath = "//textarea[@placeholder='Add comment']")
    private List<WebElement> commentFields;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][1]") // Monday
    private WebElement mondayCommentField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][2]") // Tuesday
    private WebElement tuesdayCommentField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][3]") // Wednesday
    private WebElement wednesdayCommentField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][4]") // Thursday
    private WebElement thursdayCommentField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][5]") // Friday
    private WebElement fridayCommentField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][6]") // Saturday
    private WebElement saturdayCommentField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment'][7]") // Sunday
    private WebElement sundayCommentField;

    // Timesheet list elements
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']")
    private List<WebElement> timesheetRows;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[2]")
    private List<WebElement> timesheetDates;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@class='oxd-table-row']//div[3]")
    private List<WebElement> timesheetStatuses;

    // Error messages
    @FindBy(xpath = "//div[@class='oxd-alert-content oxd-alert-content--error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message']")
    private WebElement fieldErrorMessage;

    // Success messages
    @FindBy(xpath = "//div[@class='oxd-toast-content oxd-toast-content--success']")
    private WebElement successMessage;

    // Confirmation dialogs
    @FindBy(xpath = "//div[@class='oxd-dialog-container']")
    private WebElement confirmationDialog;

    @FindBy(xpath = "//button[@type='button' and text()='Yes, Submit']")
    private WebElement yesSubmitButton;

    @FindBy(xpath = "//button[@type='button' and text()='Cancel']")
    private WebElement cancelButton;

    public TimePage() {
        super();
    }

    public void navigateToTimePage() {
        clickElement(timeMenu);
        LoggerUtil.info("Navigated to Time page");
    }

    public void navigateToTimesheets() {
        clickElement(timesheetsMenu);
        LoggerUtil.info("Navigated to Timesheets");
    }

    public void navigateToMyTimesheets() {
        clickElement(myTimesheetsLink);
        LoggerUtil.info("Navigated to My Timesheets");
    }

    public void clickCreateTimesheet() {
        clickElement(createTimesheetButton);
        LoggerUtil.info("Clicked Create Timesheet button");
    }

    public void clickEditTimesheet() {
        clickElement(editTimesheetButton);
        LoggerUtil.info("Clicked Edit Timesheet button");
    }

    public void createTimesheet(String project, String activity, String mondayTime, String mondayComment) {
        LoggerUtil.info("Creating timesheet for project: " + project + ", activity: " + activity);
        
        // Select project
        selectProject(project);
        
        // Select activity
        selectActivity(activity);
        
        // Enter Monday time and comment
        if (mondayTime != null && !mondayTime.isEmpty()) {
            sendKeysToElement(mondayTimeField, mondayTime);
        }
        
        if (mondayComment != null && !mondayComment.isEmpty()) {
            sendKeysToElement(mondayCommentField, mondayComment);
        }
        
        LoggerUtil.info("Timesheet created with Monday entry");
    }

    public void createFullTimesheet(String project, String activity, String[] times, String[] comments) {
        LoggerUtil.info("Creating full timesheet for project: " + project + ", activity: " + activity);
        
        selectProject(project);
        selectActivity(activity);
        
        // Enter times and comments for each day
        WebElement[] timeFields = {mondayTimeField, tuesdayTimeField, wednesdayTimeField, 
                                 thursdayTimeField, fridayTimeField, saturdayTimeField, sundayTimeField};
        WebElement[] commentFields = {mondayCommentField, tuesdayCommentField, wednesdayCommentField,
                                    thursdayCommentField, fridayCommentField, saturdayCommentField, sundayCommentField};
        
        for (int i = 0; i < Math.min(times.length, timeFields.length); i++) {
            if (times[i] != null && !times[i].isEmpty()) {
                sendKeysToElement(timeFields[i], times[i]);
            }
        }
        
        for (int i = 0; i < Math.min(comments.length, commentFields.length); i++) {
            if (comments[i] != null && !comments[i].isEmpty()) {
                sendKeysToElement(commentFields[i], comments[i]);
            }
        }
        
        LoggerUtil.info("Full timesheet created");
    }

    public void selectProject(String project) {
        clickElement(projectDropdown);
        
        if ("OrangeHRM".equals(project)) {
            clickElement(orangeHRMProjectOption);
        }
        
        LoggerUtil.info("Selected project: " + project);
    }

    public void selectActivity(String activity) {
        clickElement(activityDropdown);
        
        switch (activity) {
            case "Requirement Gathering":
                clickElement(requirementGatheringOption);
                break;
            case "Development":
                clickElement(developmentOption);
                break;
            case "Testing":
                clickElement(testingOption);
                break;
            default:
                LoggerUtil.warn("Unknown activity: " + activity);
        }
        
        LoggerUtil.info("Selected activity: " + activity);
    }

    public void submitTimesheet() {
        clickElement(submitTimesheetButton);
        
        // Handle confirmation dialog if present
        if (isElementDisplayed(confirmationDialog)) {
            clickElement(yesSubmitButton);
            LoggerUtil.info("Confirmed timesheet submission");
        }
        
        LoggerUtil.info("Timesheet submitted");
    }

    public void resetTimesheet() {
        clickElement(resetTimesheetButton);
        LoggerUtil.info("Timesheet reset");
    }

    public boolean isTimesheetFound(String date) {
        try {
            for (WebElement dateElement : timesheetDates) {
                if (dateElement.getText().contains(date)) {
                    LoggerUtil.info("Timesheet found for date: " + date);
                    return true;
                }
            }
            LoggerUtil.info("Timesheet not found for date: " + date);
            return false;
        } catch (Exception e) {
            LoggerUtil.error("Error searching for timesheet: " + date, e);
            return false;
        }
    }

    public String getTimesheetStatus(String date) {
        try {
            for (int i = 0; i < timesheetDates.size(); i++) {
                if (timesheetDates.get(i).getText().contains(date)) {
                    String status = timesheetStatuses.get(i).getText();
                    LoggerUtil.info("Timesheet status for " + date + ": " + status);
                    return status;
                }
            }
            LoggerUtil.warn("Timesheet not found for date: " + date);
            return "";
        } catch (Exception e) {
            LoggerUtil.error("Error getting timesheet status for date: " + date, e);
            return "";
        }
    }

    public int getTimesheetCount() {
        try {
            return timesheetRows.size();
        } catch (Exception e) {
            LoggerUtil.warn("Error getting timesheet count", e);
            return 0;
        }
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

    public void clearTimesheetForm() {
        for (WebElement timeField : timeEntryFields) {
            timeField.clear();
        }
        
        for (WebElement commentField : commentFields) {
            commentField.clear();
        }
        
        LoggerUtil.info("Cleared timesheet form");
    }

    public boolean isTimePageDisplayed() {
        try {
            return isElementDisplayed(timeMenu) && isElementDisplayed(timesheetsMenu);
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToEmployeeTimesheets() {
        clickElement(employeeTimesheetsLink);
        LoggerUtil.info("Navigated to Employee Timesheets");
    }

    public void navigateToReports() {
        clickElement(reportsLink);
        LoggerUtil.info("Navigated to Reports");
    }

    public void navigateToProjectInfo() {
        clickElement(projectInfoLink);
        LoggerUtil.info("Navigated to Project Info");
    }
}
