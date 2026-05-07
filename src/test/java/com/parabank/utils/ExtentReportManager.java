package com.parabank.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReportManager {
    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getReport() {
        if (extentReports == null) {
            try {
                Files.createDirectories(Path.of("reports"));
            } catch (Exception exception) {
                throw new IllegalStateException("Unable to create reports directory", exception);
            }
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/ParaBank-Automation-Report.html");
            sparkReporter.config().setDocumentTitle("ParaBank Automation Report");
            sparkReporter.config().setReportName("ParaBank Selenium TestNG Suite");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setCss("""
                    body { background: #f6f8fb; color: #172033; }
                    .nav-wrapper, .side-nav { background: #102a43 !important; }
                    .brand-logo { font-weight: 700; letter-spacing: .2px; }
                    .test-wrapper, .card-panel, .dashboard-view .card-panel {
                      border-radius: 8px !important;
                      box-shadow: 0 10px 30px rgba(16, 42, 67, .10) !important;
                    }
                    .badge.pass-bg, .pass-bg { background: #0f9f6e !important; }
                    .badge.fail-bg, .fail-bg { background: #d64545 !important; }
                    .badge.skip-bg, .skip-bg { background: #f59e0b !important; }
                    .test-name, .category-name { font-weight: 600; }
                    .details { border-radius: 8px; }
                    """);

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Application", "ParaBank");
            extentReports.setSystemInfo("Browser", ConfigReader.get("browser"));
        }
        return extentReports;
    }
}
