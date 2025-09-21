package com.hrms.pages;

import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LeavePage extends BasePage {

    // Navigation elements
    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//a[text()='Apply']")
    private WebElement applyLeaveLink;

    @FindBy(xpath = "//a[text()='My Leave']")
    private WebElement myLeaveLink;

    @FindBy(xpath = "//a[text()='Entitlements']")
    private WebElement entitlementsLink;

    @FindBy(xpath = "//a[text()='Reports']")
    private WebElement reportsLink;

    @FindBy(xpath = "//a[text()='Configure']")
    private WebElement configureLink;

    // Apply Leave form elements
    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement leaveTypeDropdown;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='US - Vacation']")
    private WebElement vacationLeaveOption;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='US - Personal']")
    private WebElement personalLeaveOption;

    @FindBy(xpath = "//div[@class='oxd-select-dropdown --positon-bottom']//span[text()='US - Sick']")
    private WebElement sickLeaveOption;

    @FindBy(xpath = "//input[@placeholder='yyyy-mm-dd']")
    private List<WebElement> dateFields;

    @FindBy(xpath = "//input[@placeholder='yyyy-mm-dd'][1]")
    private WebElement fromDateField;

    @FindBy(xpath = "//input[@placeholder='yyyy-mm-dd'][2]")
    private WebElement toDateField;

    @FindBy(xpath = "//textarea[@placeholder='Add comment']")
    private WebElement commentField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement applyButton;

    @FindBy(xpath = "//button[@type='button' and text()='Cancel']")
    private WebElement cancelButton;

    // Partial Days options
    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='All Days']")
    private WebElement allDaysOption;

    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='Start Day Only']")
    private WebElement startDayOnlyOption;

    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='End Day Only']")
    private WebElement endDayOnlyOption;

    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='Start and End Day Only']")
    private WebElement startAndEndDayOnlyOption;

    // Duration options
    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='Full Day']")
    private WebElement fullDayOption;

    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='Half Day - Morning']")
    private WebElement halfDayMorningOption;

    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='Half Day - Afternoon']")
    private WebElement halfDayAfternoonOption;

    @FindBy(xpath = "//div[@class='oxd-radio-wrapper']//span[text()='Specify Time']")
    private WebElement specifyTimeOption;

    // Time fields for Specify Time option
    @FindBy(xpath = "//input[@placeholder='hh:mm']")
    private List<WebElement> timeFields;

    @FindBy(xpath = "//input[@placeholder='hh:mm'][1]")
    private WebElement startTimeField;

    @FindBy(xpath = "//input[@placeholder='hh:mm'][2]")
    private WebElement endTimeField;

    // Leave balance information
    @FindBy(xpath = "//div[@class='oxd-grid-item oxd-grid-item--gutters']//p")
    private List<WebElement> leaveBalanceInfo;

    // Error messages
    @FindBy(xpath = "//div[@class='oxd-alert-content oxd-alert-content--error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message']")
    private WebElement fieldErrorMessage;

    // Success messages
    @FindBy(xpath = "//div[@class='oxd-toast-content oxd-toast-content--success']")
    private WebElement successMessage;

    // Insufficient balance popup
    @FindBy(xpath = "//div[@class='oxd-dialog-container']")
    private WebElement insufficientBalancePopup;

    @FindBy(xpath = "//button[@type='button' and text()='Ok']")
    private WebElement okButton;

    @FindBy(xpath = "//button[@type='button' and text()='Cancel']")
    private WebElement popupCancelButton;

    public LeavePage() {
        super();
    }

    public void navigateToLeavePage() {
        clickElement(leaveMenu);
        LoggerUtil.info("Navigated to Leave page");
    }

    public void clickApplyLeave() {
        clickElement(applyLeaveLink);
        LoggerUtil.info("Clicked Apply Leave link");
    }

    public void applyLeave(String leaveType, String fromDate, String toDate, String comment, String partialDays, String duration) {
        LoggerUtil.info("Applying leave: " + leaveType + " from " + fromDate + " to " + toDate);
        
        // Select leave type
        selectLeaveType(leaveType);
        
        // Enter dates
        sendKeysToElement(fromDateField, fromDate);
        sendKeysToElement(toDateField, toDate);
        
        // Select partial days option
        selectPartialDays(partialDays);
        
        // Select duration option
        selectDuration(duration);
        
        // Enter comment
        if (comment != null && !comment.isEmpty()) {
            sendKeysToElement(commentField, comment);
        }
        
        clickElement(applyButton);
        LoggerUtil.info("Leave application submitted");
    }

    public void applyLeaveWithTime(String leaveType, String fromDate, String toDate, String comment, String startTime, String endTime) {
        LoggerUtil.info("Applying leave with time: " + leaveType + " from " + fromDate + " to " + toDate);
        
        selectLeaveType(leaveType);
        sendKeysToElement(fromDateField, fromDate);
        sendKeysToElement(toDateField, toDate);
        selectDuration("Specify Time");
        sendKeysToElement(startTimeField, startTime);
        sendKeysToElement(endTimeField, endTime);
        
        if (comment != null && !comment.isEmpty()) {
            sendKeysToElement(commentField, comment);
        }
        
        clickElement(applyButton);
        LoggerUtil.info("Leave application with time submitted");
    }

    public void selectLeaveType(String leaveType) {
        clickElement(leaveTypeDropdown);
        
        switch (leaveType) {
            case "US - Vacation":
                clickElement(vacationLeaveOption);
                break;
            case "US - Personal":
                clickElement(personalLeaveOption);
                break;
            case "US - Sick":
                clickElement(sickLeaveOption);
                break;
            default:
                LoggerUtil.warn("Unknown leave type: " + leaveType);
        }
        
        LoggerUtil.info("Selected leave type: " + leaveType);
    }

    public void selectPartialDays(String partialDays) {
        switch (partialDays) {
            case "All Days":
                clickElement(allDaysOption);
                break;
            case "Start Day Only":
                clickElement(startDayOnlyOption);
                break;
            case "End Day Only":
                clickElement(endDayOnlyOption);
                break;
            case "Start and End Day Only":
                clickElement(startAndEndDayOnlyOption);
                break;
            default:
                LoggerUtil.warn("Unknown partial days option: " + partialDays);
        }
        
        LoggerUtil.info("Selected partial days: " + partialDays);
    }

    public void selectDuration(String duration) {
        switch (duration) {
            case "Full Day":
                clickElement(fullDayOption);
                break;
            case "Half Day - Morning":
                clickElement(halfDayMorningOption);
                break;
            case "Half Day - Afternoon":
                clickElement(halfDayAfternoonOption);
                break;
            case "Specify Time":
                clickElement(specifyTimeOption);
                break;
            default:
                LoggerUtil.warn("Unknown duration option: " + duration);
        }
        
        LoggerUtil.info("Selected duration: " + duration);
    }

    public void handleInsufficientBalancePopup() {
        try {
            if (isElementDisplayed(insufficientBalancePopup)) {
                LoggerUtil.info("Insufficient balance popup detected");
                clickElement(okButton);
                LoggerUtil.info("Accepted insufficient balance popup");
            }
        } catch (Exception e) {
            LoggerUtil.warn("Error handling insufficient balance popup", e);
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

    public boolean isInsufficientBalancePopupDisplayed() {
        try {
            return isElementDisplayed(insufficientBalancePopup);
        } catch (Exception e) {
            return false;
        }
    }

    public String getLeaveBalanceInfo() {
        try {
            StringBuilder balanceInfo = new StringBuilder();
            for (WebElement info : leaveBalanceInfo) {
                balanceInfo.append(info.getText()).append("; ");
            }
            return balanceInfo.toString();
        } catch (Exception e) {
            LoggerUtil.warn("Error getting leave balance info", e);
            return "";
        }
    }

    public void clickMyLeave() {
        clickElement(myLeaveLink);
        LoggerUtil.info("Clicked My Leave link");
    }

    public void clickEntitlements() {
        clickElement(entitlementsLink);
        LoggerUtil.info("Clicked Entitlements link");
    }

    public void clickReports() {
        clickElement(reportsLink);
        LoggerUtil.info("Clicked Reports link");
    }

    public void clickConfigure() {
        clickElement(configureLink);
        LoggerUtil.info("Clicked Configure link");
    }

    public boolean isLeavePageDisplayed() {
        try {
            return isElementDisplayed(leaveMenu) && isElementDisplayed(applyLeaveLink);
        } catch (Exception e) {
            return false;
        }
    }

    public void clearLeaveForm() {
        fromDateField.clear();
        toDateField.clear();
        commentField.clear();
        LoggerUtil.info("Cleared leave form");
    }
}
