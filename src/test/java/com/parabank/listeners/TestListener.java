package com.parabank.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.parabank.utils.DriverFactory;
import com.parabank.utils.ExtentReportManager;
import com.parabank.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final ExtentReports REPORT = ExtentReportManager.getReport();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        TEST.set(REPORT.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest extentTest = TEST.get();
        extentTest.log(Status.FAIL, result.getThrowable());
        try {
            WebDriver driver = DriverFactory.getDriver();
            String screenshotPath = ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
            extentTest.addScreenCaptureFromPath(screenshotPath);
        } catch (Exception exception) {
            extentTest.warning("Screenshot capture failed: " + exception.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        REPORT.flush();
        TEST.remove();
    }
}
