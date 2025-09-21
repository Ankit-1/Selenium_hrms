package com.hrms.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardTitle;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//span[text()='Recruitment']")
    private WebElement recruitmentMenu;

    @FindBy(xpath = "//span[text()='My Info']")
    private WebElement myInfoMenu;

    @FindBy(xpath = "//span[text()='Performance']")
    private WebElement performanceMenu;

    @FindBy(xpath = "//span[text()='Dashboard']")
    private WebElement dashboardMenu;

    @FindBy(xpath = "//span[text()='Directory']")
    private WebElement directoryMenu;

    @FindBy(xpath = "//span[text()='Maintenance']")
    private WebElement maintenanceMenu;

    @FindBy(xpath = "//span[text()='Claim']")
    private WebElement claimMenu;

    @FindBy(xpath = "//span[text()='Buzz']")
    private WebElement buzzMenu;

    @FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    private WebElement userDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutLink;

    public DashboardPage() {
        super();
    }

    public boolean isDashboardDisplayed() {
        try {
            waitForElementToBeVisible(dashboardTitle);
            return dashboardTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getDashboardTitle() {
        if (isDashboardDisplayed()) {
            return dashboardTitle.getText();
        }
        return "";
    }

    public void clickAdminMenu() {
        clickElement(adminMenu);
    }

    public void clickPimMenu() {
        clickElement(pimMenu);
    }

    public void clickLeaveMenu() {
        clickElement(leaveMenu);
    }

    public void clickTimeMenu() {
        clickElement(timeMenu);
    }

    public void clickRecruitmentMenu() {
        clickElement(recruitmentMenu);
    }

    public void clickMyInfoMenu() {
        clickElement(myInfoMenu);
    }

    public void clickPerformanceMenu() {
        clickElement(performanceMenu);
    }

    public void clickDashboardMenu() {
        clickElement(dashboardMenu);
    }

    public void clickDirectoryMenu() {
        clickElement(directoryMenu);
    }

    public void clickMaintenanceMenu() {
        clickElement(maintenanceMenu);
    }

    public void clickClaimMenu() {
        clickElement(claimMenu);
    }

    public void clickBuzzMenu() {
        clickElement(buzzMenu);
    }

    public void clickUserDropdown() {
        clickElement(userDropdown);
    }

    public void clickLogout() {
        clickUserDropdown();
        clickElement(logoutLink);
    }

    public String getLoggedInUserName() {
        try {
            waitForElementToBeVisible(userDropdown);
            return userDropdown.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
