package com.hrms.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestUtils {
    private static final int EXPLICIT_WAIT = ConfigReader.getIntProperty("explicit.wait", 20);

    public static void waitForElementToBeVisible(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(EXPLICIT_WAIT));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForElementToBeClickable(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(EXPLICIT_WAIT));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void waitForElementToBePresent(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(EXPLICIT_WAIT));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void takeScreenshot(WebDriver driver, String testName) {
        if (ConfigReader.getBooleanProperty("screenshot.on.failure", true)) {
            try {
                TakesScreenshot screenshot = (TakesScreenshot) driver;
                byte[] sourceFile = screenshot.getScreenshotAs(OutputType.BYTES);
                
                String screenshotPath = ConfigReader.getProperty("screenshot.path", "target/screenshots/");
                createDirectoryIfNotExists(screenshotPath);
                
                String fileName = testName + "_" + getCurrentTimestamp() + ".png";
                Path destinationPath = Paths.get(screenshotPath + fileName);
                Files.write(destinationPath, sourceFile);
                
                System.out.println("Screenshot saved: " + destinationPath.toAbsolutePath());
            } catch (IOException e) {
                System.err.println("Failed to take screenshot: " + e.getMessage());
            }
        }
    }

    public static void createDirectoryIfNotExists(String directoryPath) {
        try {
            Path path = Paths.get(directoryPath);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (IOException e) {
            System.err.println("Failed to create directory: " + e.getMessage());
        }
    }

    public static String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    }

    public static void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public static void clickElement(WebDriver driver, WebElement element) {
        waitForElementToBeClickable(driver, element);
        scrollToElement(driver, element);
        element.click();
    }

    public static void sendKeysToElement(WebDriver driver, WebElement element, String text) {
        waitForElementToBeVisible(driver, element);
        element.clear();
        element.sendKeys(text);
    }
}
