package com.hrms.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.hrms.utils.LoggerUtil;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentTest test;
    private static final String REPORT_DIR = "target/reports/";
    private static final String REPORT_NAME = "HRMS_Test_Report.html";

    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance();
        }
        return extent;
    }

    private static void createInstance() {
        try {
            // Create report directory if it doesn't exist
            File reportDir = new File(REPORT_DIR);
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            // Create ExtentReports instance
            extent = new ExtentReports();

            // Create ExtentSparkReporter
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String reportPath = REPORT_DIR + "HRMS_Test_Report_" + timestamp + ".html";
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            // Configure the reporter
            sparkReporter.config().setDocumentTitle(ConfigReader.getProperty("extent.report.title", "OrangeHRM Automation Test Report"));
            sparkReporter.config().setReportName(ConfigReader.getProperty("extent.report.name", "HRMS Test Execution Report"));
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            sparkReporter.config().setEncoding("UTF-8");

            // Attach reporter to ExtentReports
            extent.attachReporter(sparkReporter);

            // Set system information
            extent.setSystemInfo("Application", "OrangeHRM Demo");
            extent.setSystemInfo("URL", ConfigReader.getProperty("base.url"));
            extent.setSystemInfo("Browser", ConfigReader.getProperty("browser", "Chrome"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("Test Environment", "Demo");

            LoggerUtil.info("ExtentReports instance created successfully");
        } catch (Exception e) {
            LoggerUtil.error("Failed to create ExtentReports instance", e);
        }
    }

    public static ExtentTest createTest(String testName, String description) {
        test = getInstance().createTest(testName, description);
        LoggerUtil.info("Created ExtentTest: " + testName);
        return test;
    }

    public static ExtentTest createTest(String testName) {
        return createTest(testName, "");
    }

    public static void logInfo(String message) {
        if (test != null) {
            test.info(message);
        }
        LoggerUtil.info(message);
    }

    public static void logPass(String message) {
        if (test != null) {
            test.pass(MarkupHelper.createLabel(message, ExtentColor.GREEN));
        }
        LoggerUtil.info("PASS: " + message);
    }

    public static void logFail(String message) {
        if (test != null) {
            test.fail(MarkupHelper.createLabel(message, ExtentColor.RED));
        }
        LoggerUtil.error("FAIL: " + message);
    }

    public static void logFail(String message, Throwable throwable) {
        if (test != null) {
            test.fail(message);
            test.fail(throwable);
        }
        LoggerUtil.error("FAIL: " + message, throwable);
    }

    public static void logSkip(String message) {
        if (test != null) {
            test.skip(MarkupHelper.createLabel(message, ExtentColor.YELLOW));
        }
        LoggerUtil.warn("SKIP: " + message);
    }

    public static void logWarning(String message) {
        if (test != null) {
            test.warning(MarkupHelper.createLabel(message, ExtentColor.ORANGE));
        }
        LoggerUtil.warn("WARNING: " + message);
    }

    public static void addScreenshot(WebDriver driver, String screenshotName) {
        try {
            if (test != null && driver != null) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(driver, screenshotName);
                if (!screenshotPath.isEmpty()) {
                    test.addScreenCaptureFromPath(screenshotPath);
                    LoggerUtil.info("Screenshot added to report: " + screenshotPath);
                }
            }
        } catch (Exception e) {
            LoggerUtil.error("Failed to add screenshot to report", e);
        }
    }

    public static void addScreenshot(WebDriver driver, String screenshotName, String additionalInfo) {
        try {
            if (test != null && driver != null) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(driver, screenshotName, additionalInfo);
                if (!screenshotPath.isEmpty()) {
                    test.addScreenCaptureFromPath(screenshotPath);
                    LoggerUtil.info("Screenshot added to report: " + screenshotPath);
                }
            }
        } catch (Exception e) {
            LoggerUtil.error("Failed to add screenshot to report", e);
        }
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
            LoggerUtil.info("ExtentReports flushed successfully");
        }
    }

    public static void close() {
        if (extent != null) {
            // ExtentReports doesn't have a close method in version 5.x
            LoggerUtil.info("ExtentReports closed successfully");
        }
    }

    public static ExtentTest getCurrentTest() {
        return test;
    }

    public static void assignCategory(String category) {
        if (test != null) {
            test.assignCategory(category);
        }
    }

    public static void assignAuthor(String author) {
        if (test != null) {
            test.assignAuthor(author);
        }
    }

    public static void assignDevice(String device) {
        if (test != null) {
            test.assignDevice(device);
        }
    }
}
