package com.parabank.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance("output/reports/extent-report.html");
        }
        return extent;
    }

    public static ExtentReports createInstance(String fileName) {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(fileName);


        sparkReporter.config().setTheme(Theme.DARK); // DARK or STANDARD
        sparkReporter.config().setDocumentTitle("ParaBank Automation Report");
        sparkReporter.config().setReportName("Functional Regression Suite");
        sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");


        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);


        extent.setSystemInfo("Project", "ParaBank Web Automation");
        extent.setSystemInfo("Tester", "Rahul Shaw");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Browser", "Chrome/Firefox");

        return extent;
    }
}
