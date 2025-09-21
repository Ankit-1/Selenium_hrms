package com.hrms.utils;

import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {
    private static final String SCREENSHOT_DIR = "target/screenshots/";
    private static final String DATE_FORMAT = "yyyyMMdd_HHmmss";

    public static String captureScreenshot(WebDriver driver, String testName) {
        return captureScreenshot(driver, testName, "");
    }

    public static String captureScreenshot(WebDriver driver, String testName, String additionalInfo) {
        try {
            createScreenshotDirectory();
            
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            byte[] sourceFile = screenshot.getScreenshotAs(OutputType.BYTES);
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DATE_FORMAT));
            String fileName = testName + "_" + timestamp + 
                (additionalInfo.isEmpty() ? "" : "_" + additionalInfo) + ".png";
            
            Path destinationPath = Paths.get(SCREENSHOT_DIR + fileName);
            Files.write(destinationPath, sourceFile);
            
            String screenshotPath = destinationPath.toAbsolutePath().toString();
            LoggerUtil.info("Screenshot captured: " + screenshotPath);
            return screenshotPath;
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to capture screenshot: " + e.getMessage());
            return "";
        }
    }

    public static String captureElementScreenshot(WebDriver driver, WebElement element, String testName) {
        return captureElementScreenshot(driver, element, testName, "");
    }

    public static String captureElementScreenshot(WebDriver driver, WebElement element, String testName, String additionalInfo) {
        try {
            createScreenshotDirectory();
            
            byte[] sourceFile = element.getScreenshotAs(OutputType.BYTES);
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DATE_FORMAT));
            String fileName = testName + "_element_" + timestamp + 
                (additionalInfo.isEmpty() ? "" : "_" + additionalInfo) + ".png";
            
            Path destinationPath = Paths.get(SCREENSHOT_DIR + fileName);
            Files.write(destinationPath, sourceFile);
            
            String screenshotPath = destinationPath.toAbsolutePath().toString();
            LoggerUtil.info("Element screenshot captured: " + screenshotPath);
            return screenshotPath;
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to capture element screenshot: " + e.getMessage());
            return "";
        }
    }

    public static String captureFullPageScreenshot(WebDriver driver, String testName) {
        return captureFullPageScreenshot(driver, testName, "");
    }

    public static String captureFullPageScreenshot(WebDriver driver, String testName, String additionalInfo) {
        try {
            createScreenshotDirectory();
            
            // Scroll to top of page
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, 0);");
            
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            byte[] sourceFile = screenshot.getScreenshotAs(OutputType.BYTES);
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DATE_FORMAT));
            String fileName = testName + "_fullpage_" + timestamp + 
                (additionalInfo.isEmpty() ? "" : "_" + additionalInfo) + ".png";
            
            Path destinationPath = Paths.get(SCREENSHOT_DIR + fileName);
            Files.write(destinationPath, sourceFile);
            
            String screenshotPath = destinationPath.toAbsolutePath().toString();
            LoggerUtil.info("Full page screenshot captured: " + screenshotPath);
            return screenshotPath;
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to capture full page screenshot: " + e.getMessage());
            return "";
        }
    }

    private static void createScreenshotDirectory() {
        try {
            Path path = Paths.get(SCREENSHOT_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                LoggerUtil.info("Created screenshot directory: " + SCREENSHOT_DIR);
            }
        } catch (IOException e) {
            LoggerUtil.error("Failed to create screenshot directory: " + e.getMessage());
        }
    }

    public static void deleteOldScreenshots(int daysOld) {
        try {
            Path screenshotDir = Paths.get(SCREENSHOT_DIR);
            if (Files.exists(screenshotDir)) {
                Files.walk(screenshotDir)
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        try {
                            return Files.getLastModifiedTime(path).toInstant()
                                .isBefore(java.time.Instant.now().minus(daysOld, java.time.temporal.ChronoUnit.DAYS));
                        } catch (IOException e) {
                            return false;
                        }
                    })
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                            LoggerUtil.info("Deleted old screenshot: " + path.getFileName());
                        } catch (IOException e) {
                            LoggerUtil.warn("Failed to delete old screenshot: " + path.getFileName());
                        }
                    });
            }
        } catch (IOException e) {
            LoggerUtil.error("Failed to delete old screenshots: " + e.getMessage());
        }
    }

    public static String getScreenshotDirectory() {
        return SCREENSHOT_DIR;
    }
}
