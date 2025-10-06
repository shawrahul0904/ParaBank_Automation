package com.parabank.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.parabank.managers.DriverManager;
import com.parabank.utils.ExtentManager;
import com.parabank.utils.Log;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public static ExtentTest getExtentTest() {
        return testThread.get();
    }

    @Override
    public void onStart(ITestContext context) {
        Log log = new Log(TestListener.class);
        log.info("=== Starting Test Suite: " + context.getName() + " ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        Log log = new Log(TestListener.class);
        log.info("=== Finished Test Suite: " + context.getName() + " ===");
        extent.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        Log log = new Log(result.getTestClass().getRealClass());
        log.info("==== STARTING TEST: " + result.getName() + " ====");

        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();

        ExtentTest test = extent.createTest(testName, description)
                .assignCategory(result.getTestClass().getName())
                .assignAuthor("Rahul Shaw");

        testThread.set(test);
        test.log(Status.INFO, "Test started at: " + LocalDateTime.now());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = testThread.get();
        test.log(Status.PASS, "Test Passed");
        test.log(Status.INFO, "Execution Time: " + getExecutionTime(result) + " ms");

        Log log = new Log(result.getTestClass().getRealClass());
        log.info("==== TEST PASSED: " + result.getName() + " ====");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = testThread.get();
        Log log = new Log(result.getTestClass().getRealClass());

        log.error("==== TEST FAILED: " + result.getName() + " ====");
        log.error("Reason: " + result.getThrowable());

        test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
        test.log(Status.INFO, "Execution Time: " + getExecutionTime(result) + " ms");


        String screenshotPath = captureScreenshot(result.getName());

        if (screenshotPath != null) {

            test.addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
            log.info("Screenshot attached to Extent Report: " + screenshotPath);
        } else {
            test.log(Status.WARNING, "No screenshot captured (WebDriver was null)");
        }


        String stackTrace = getStackTrace(result.getThrowable());
        test.log(Status.FAIL, stackTrace);
    }


    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = testThread.get();
        test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        test.log(Status.INFO, "Execution Time: " + getExecutionTime(result) + " ms");

        Log log = new Log(result.getTestClass().getRealClass());
        log.warn("==== TEST SKIPPED: " + result.getName() + " ====");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override
    public void onTestFailedWithTimeout(ITestResult result) { onTestFailure(result); }



    private String captureScreenshot(String testName) {
        WebDriver driver = DriverManager.getDriver();

        if (driver == null) {
            return null;
        }

        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String screenshotDir = "output/screenshots/";
            String screenshotPath = screenshotDir + testName + "_" + timestamp + ".png";

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinyFile = new File(screenshotPath);


            destinyFile.getParentFile().mkdirs();

            FileUtils.copyFile(srcFile, destinyFile);

            return destinyFile.getAbsolutePath();
        } catch (IOException e) {
            return null;
        }
    }


    private String getExecutionTime(ITestResult result) {
        long duration = result.getEndMillis() - result.getStartMillis();
        return String.valueOf(duration);
    }

    private String getStackTrace(Throwable throwable) {
        if (throwable == null) return "No stack trace available";
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement element : throwable.getStackTrace()) {
            sb.append(element.toString()).append("<br>");
        }
        return sb.toString();
    }
}
