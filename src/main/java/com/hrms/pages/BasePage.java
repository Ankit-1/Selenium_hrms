package com.hrms.pages;

import com.hrms.utils.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getIntProperty("explicit.wait", 20)));
        PageFactory.initElements(driver, this);
        LoggerUtil.info("Initialized page: " + this.getClass().getSimpleName());
    }

    protected void clickElement(WebElement element) {
        try {
            WaitHelper.waitForElementToBeClickable(driver, element);
            element.click();
            LoggerUtil.info("Clicked element: " + element);
        } catch (Exception e) {
            LoggerUtil.error("Failed to click element: " + element, e);
            throw e;
        }
    }

    protected void sendKeysToElement(WebElement element, String text) {
        try {
            WaitHelper.waitForElementToBeVisible(driver, element);
            element.clear();
            element.sendKeys(text);
            LoggerUtil.info("Entered text '" + text + "' in element: " + element);
        } catch (Exception e) {
            LoggerUtil.error("Failed to send keys to element: " + element, e);
            throw e;
        }
    }

    protected void waitForElementToBeVisible(WebElement element) {
        WaitHelper.waitForElementToBeVisible(driver, element);
    }

    protected void waitForElementToBeClickable(WebElement element) {
        WaitHelper.waitForElementToBeClickable(driver, element);
    }

    protected void scrollToElement(WebElement element) {
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            LoggerUtil.info("Scrolled to element: " + element);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to element: " + element, e);
        }
    }

    protected void selectDropdownOption(WebElement dropdown, String optionText) {
        try {
            clickElement(dropdown);
            // Implementation depends on the dropdown type (Select, custom dropdown, etc.)
            LoggerUtil.info("Selected dropdown option: " + optionText);
        } catch (Exception e) {
            LoggerUtil.error("Failed to select dropdown option: " + optionText, e);
            throw e;
        }
    }

    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            LoggerUtil.warn("Element not displayed: " + element);
            return false;
        }
    }

    protected boolean isElementEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            LoggerUtil.warn("Element not enabled: " + element);
            return false;
        }
    }

    protected String getElementText(WebElement element) {
        try {
            WaitHelper.waitForElementToBeVisible(driver, element);
            return element.getText();
        } catch (Exception e) {
            LoggerUtil.error("Failed to get text from element: " + element, e);
            return "";
        }
    }

    protected String getElementAttribute(WebElement element, String attribute) {
        try {
            return element.getAttribute(attribute);
        } catch (Exception e) {
            LoggerUtil.error("Failed to get attribute '" + attribute + "' from element: " + element, e);
            return "";
        }
    }

    public String getPageTitle() {
        String title = driver.getTitle();
        LoggerUtil.info("Page title: " + title);
        return title;
    }

    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        LoggerUtil.info("Current URL: " + url);
        return url;
    }

    public void navigateTo(String url) {
        try {
            driver.get(url);
            WaitHelper.waitForPageLoad(driver);
            LoggerUtil.info("Navigated to: " + url);
        } catch (Exception e) {
            LoggerUtil.error("Failed to navigate to: " + url, e);
            throw e;
        }
    }

    public void refreshPage() {
        driver.navigate().refresh();
        WaitHelper.waitForPageLoad(driver);
        LoggerUtil.info("Page refreshed");
    }

    public void goBack() {
        driver.navigate().back();
        WaitHelper.waitForPageLoad(driver);
        LoggerUtil.info("Navigated back");
    }

    public void goForward() {
        driver.navigate().forward();
        WaitHelper.waitForPageLoad(driver);
        LoggerUtil.info("Navigated forward");
    }

    protected void handleAlert(boolean accept) {
        try {
            WaitHelper.waitForAlertToBePresent(driver);
            if (accept) {
                driver.switchTo().alert().accept();
                LoggerUtil.info("Alert accepted");
            } else {
                driver.switchTo().alert().dismiss();
                LoggerUtil.info("Alert dismissed");
            }
        } catch (Exception e) {
            LoggerUtil.warn("No alert present or failed to handle alert: " + e.getMessage());
        }
    }

    protected void switchToFrame(WebElement frame) {
        try {
            driver.switchTo().frame(frame);
            LoggerUtil.info("Switched to frame: " + frame);
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to frame: " + frame, e);
            throw e;
        }
    }

    protected void switchToDefaultContent() {
        try {
            driver.switchTo().defaultContent();
            LoggerUtil.info("Switched to default content");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to default content", e);
            throw e;
        }
    }

    public void takeScreenshot(String testName) {
        if (ConfigReader.getBooleanProperty("screenshot.on.failure", true)) {
            ScreenshotUtil.captureScreenshot(driver, testName);
        }
    }

    public void takeScreenshot(String testName, String additionalInfo) {
        if (ConfigReader.getBooleanProperty("screenshot.on.failure", true)) {
            ScreenshotUtil.captureScreenshot(driver, testName, additionalInfo);
        }
    }
}