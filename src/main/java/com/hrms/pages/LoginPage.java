package com.hrms.pages;

import com.hrms.utils.ConfigReader;
import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@class='oxd-alert-content oxd-alert-content--error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//h5[text()='Login']")
    private WebElement loginPageTitle;

    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//div[@class='orangehrm-login-footer-sm']//a")
    private List<WebElement> socialMediaLinks;

    @FindBy(xpath = "//img[@alt='company-branding']")
    private WebElement companyLogo;

    public LoginPage() {
        super();
    }

    public void navigateToLoginPage() {
        String loginUrl = ConfigReader.getProperty("login.url");
        navigateTo(loginUrl);
        LoggerUtil.info("Navigated to login page: " + loginUrl);
    }

    public void enterUsername(String username) {
        sendKeysToElement(usernameField, username);
        LoggerUtil.info("Entered username: " + username);
    }

    public void enterPassword(String password) {
        sendKeysToElement(passwordField, password);
        LoggerUtil.info("Entered password");
    }

    public void clickLoginButton() {
        clickElement(loginButton);
        LoggerUtil.info("Clicked login button");
    }

    public void login(String username, String password) {
        LoggerUtil.info("Attempting login with username: " + username);
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public void loginWithAdminCredentials() {
        String adminUsername = ConfigReader.getProperty("admin.username");
        String adminPassword = ConfigReader.getProperty("admin.password");
        login(adminUsername, adminPassword);
        LoggerUtil.info("Logged in with admin credentials");
    }

    public boolean isLoginPageDisplayed() {
        try {
            waitForElementToBeVisible(loginPageTitle);
            boolean isDisplayed = loginPageTitle.isDisplayed();
            LoggerUtil.info("Login page displayed: " + isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            LoggerUtil.warn("Login page not displayed", e);
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            waitForElementToBeVisible(errorMessage);
            boolean isDisplayed = isElementDisplayed(errorMessage);
            LoggerUtil.info("Error message displayed: " + isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            LoggerUtil.warn("Error checking error message display", e);
            return false;
        }
    }

    public String getErrorMessageText() {
        if (isErrorMessageDisplayed()) {
            String errorText = getElementText(errorMessage);
            LoggerUtil.info("Error message text: " + errorText);
            return errorText;
        }
        return "";
    }

    public void clickForgotPassword() {
        clickElement(forgotPasswordLink);
        LoggerUtil.info("Clicked forgot password link");
    }

    public boolean isCompanyLogoDisplayed() {
        try {
waitForElementToBeVisible(companyLogo);
            return isElementDisplayed(companyLogo);
        } catch (Exception e) {
            LoggerUtil.warn("Error checking company logo display", e);
            return false;
        }
    }

    public int getSocialMediaLinksCount() {
        try {
            return socialMediaLinks.size();
        } catch (Exception e) {
            LoggerUtil.warn("Error getting social media links count", e);
            return 0;
        }
    }

    public void clearLoginForm() {
        usernameField.clear();
        passwordField.clear();
        LoggerUtil.info("Cleared login form");
    }

    public boolean isLoginButtonEnabled() {
        try {
            return isElementEnabled(loginButton);
        } catch (Exception e) {
            LoggerUtil.warn("Error checking login button enabled state", e);
            return false;
        }
    }

    public String getUsernameFieldValue() {
        return getElementAttribute(usernameField, "value");
    }

    public String getPasswordFieldValue() {
        return getElementAttribute(passwordField, "value");
    }
}
