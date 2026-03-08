package com.orangehrm.stepdefinitions;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.orangehrm.utils.ExtentReportManager;

public class ExtentReportListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Starting Test Suite: " + context.getSuite().getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        ExtentReportManager.createTest(testName, description);
        System.out.println("Test Started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.PASS, "✅ Test Passed: " + result.getMethod().getMethodName());
            System.out.println("✅ Test Passed: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.FAIL, "❌ Test Failed: " + result.getMethod().getMethodName());
            test.log(Status.FAIL, "Error Details: " + result.getThrowable().getMessage());
            
            // Attach stack trace
            Throwable throwable = result.getThrowable();
            if (throwable != null) {
                String stackTrace = getStackTrace(throwable);
                test.log(Status.FAIL, stackTrace);
            }
            System.out.println("❌ Test Failed: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.SKIP, "⏭️ Test Skipped: " + result.getMethod().getMethodName());
            System.out.println("⏭️ Test Skipped: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.WARNING, "⚠️ Test: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test Suite Finished: " + context.getSuite().getName());
        ExtentReportManager.flushReport();
        System.out.println("✅ Extent Report Generated: " + ExtentReportManager.getReportPath());
    }

    private String getStackTrace(Throwable throwable) {
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] elements = throwable.getStackTrace();
        for (StackTraceElement element : elements) {
            sb.append(element.toString()).append("\n");
        }
        return sb.toString();
    }
}
