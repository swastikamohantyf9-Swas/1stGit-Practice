package com.orangehrm.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {
    private static ExtentReports extentReports;
    private static ExtentTest extentTest;
    private static final String REPORT_PATH = "reports/";
    private static final String REPORT_NAME = "ExtentReport_" + 
                                               new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date()) + 
                                               ".html";

    public static ExtentReports getInstance() {
        if (extentReports == null) {
            initializeExtentReport();
        }
        return extentReports;
    }

    public static void initializeExtentReport() {
        new File(REPORT_PATH).mkdirs();
        String reportPath = REPORT_PATH + REPORT_NAME;
        
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setDocumentTitle("Orange HRM Test Report");
        sparkReporter.config().setReportName("Orange HRM Playwright BDD");
        sparkReporter.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.DARK);

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Environment", "QA");
        extentReports.setSystemInfo("Tester", "Automation Team");
        extentReports.setSystemInfo("Browser", "Chromium");
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
    }

    public static ExtentTest createTest(String testName, String description) {
        extentTest = getInstance().createTest(testName, description);
        return extentTest;
    }

    public static ExtentTest getTest() {
        return extentTest;
    }

    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    public static String getReportPath() {
        return REPORT_PATH + REPORT_NAME;
    }
}
