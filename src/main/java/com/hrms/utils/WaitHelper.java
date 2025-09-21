package com.hrms.utils;

import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitHelper {
    private static final int DEFAULT_TIMEOUT = 20;
    private static final int POLLING_INTERVAL = 500;

    public static void waitForElementToBeVisible(WebDriver driver, WebElement element) {
        waitForElementToBeVisible(driver, element, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToBeVisible(WebDriver driver, WebElement element, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.visibilityOf(element));
            LoggerUtil.info("Element is visible: " + element);
        } catch (TimeoutException e) {
            LoggerUtil.error("Element not visible within " + timeoutInSeconds + " seconds: " + element);
            throw e;
        }
    }

    public static void waitForElementToBeClickable(WebDriver driver, WebElement element) {
        waitForElementToBeClickable(driver, element, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToBeClickable(WebDriver driver, WebElement element, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            LoggerUtil.info("Element is clickable: " + element);
        } catch (TimeoutException e) {
            LoggerUtil.error("Element not clickable within " + timeoutInSeconds + " seconds: " + element);
            throw e;
        }
    }

    public static void waitForElementToBePresent(WebDriver driver, By locator) {
        waitForElementToBePresent(driver, locator, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToBePresent(WebDriver driver, By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            LoggerUtil.info("Element is present: " + locator);
        } catch (TimeoutException e) {
            LoggerUtil.error("Element not present within " + timeoutInSeconds + " seconds: " + locator);
            throw e;
        }
    }

    public static void waitForElementToDisappear(WebDriver driver, WebElement element) {
        waitForElementToDisappear(driver, element, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToDisappear(WebDriver driver, WebElement element, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.invisibilityOf(element));
            LoggerUtil.info("Element disappeared: " + element);
        } catch (TimeoutException e) {
            LoggerUtil.warn("Element did not disappear within " + timeoutInSeconds + " seconds: " + element);
        }
    }

    public static void waitForTextToBePresentInElement(WebDriver driver, WebElement element, String text) {
        waitForTextToBePresentInElement(driver, element, text, DEFAULT_TIMEOUT);
    }

    public static void waitForTextToBePresentInElement(WebDriver driver, WebElement element, String text, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.textToBePresentInElement(element, text));
            LoggerUtil.info("Text '" + text + "' is present in element: " + element);
        } catch (TimeoutException e) {
            LoggerUtil.error("Text '" + text + "' not present in element within " + timeoutInSeconds + " seconds: " + element);
            throw e;
        }
    }

    public static void waitForUrlToContain(WebDriver driver, String urlFragment) {
        waitForUrlToContain(driver, urlFragment, DEFAULT_TIMEOUT);
    }

    public static void waitForUrlToContain(WebDriver driver, String urlFragment, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.urlContains(urlFragment));
            LoggerUtil.info("URL contains: " + urlFragment);
        } catch (TimeoutException e) {
            LoggerUtil.error("URL does not contain '" + urlFragment + "' within " + timeoutInSeconds + " seconds");
            throw e;
        }
    }

    public static void waitForAlertToBePresent(WebDriver driver) {
        waitForAlertToBePresent(driver, DEFAULT_TIMEOUT);
    }

    public static void waitForAlertToBePresent(WebDriver driver, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.alertIsPresent());
            LoggerUtil.info("Alert is present");
        } catch (TimeoutException e) {
            LoggerUtil.error("Alert not present within " + timeoutInSeconds + " seconds");
            throw e;
        }
    }

    public static void waitForNumberOfElementsToBe(WebDriver driver, By locator, int expectedCount) {
        waitForNumberOfElementsToBe(driver, locator, expectedCount, DEFAULT_TIMEOUT);
    }

    public static void waitForNumberOfElementsToBe(WebDriver driver, By locator, int expectedCount, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.numberOfElementsToBe(locator, expectedCount));
            LoggerUtil.info("Number of elements is " + expectedCount + " for locator: " + locator);
        } catch (TimeoutException e) {
            LoggerUtil.error("Number of elements is not " + expectedCount + " within " + timeoutInSeconds + " seconds for locator: " + locator);
            throw e;
        }
    }

    public static void fluentWait(WebDriver driver, WebElement element) {
        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(DEFAULT_TIMEOUT))
                .pollingEvery(Duration.ofMillis(POLLING_INTERVAL))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        fluentWait.until(ExpectedConditions.elementToBeClickable(element));
        LoggerUtil.info("Fluent wait completed for element: " + element);
    }

    public static void waitForPageLoad(WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState").equals("complete"));
            LoggerUtil.info("Page load completed");
        } catch (TimeoutException e) {
            LoggerUtil.error("Page did not load within " + DEFAULT_TIMEOUT + " seconds");
            throw e;
        }
    }

    public static void waitForElementToBeStale(WebDriver driver, WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.stalenessOf(element));
            LoggerUtil.info("Element became stale: " + element);
        } catch (TimeoutException e) {
            LoggerUtil.warn("Element did not become stale within " + DEFAULT_TIMEOUT + " seconds: " + element);
        }
    }
}
