package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.BeforeTest;

public class ExtentReporterNG {
    static ExtentReports extentReport;

    public static ExtentReports getReporterObject(){

        //ExtentReports, ExtentSparkReporter are the two classes that has a huge role in creating extent reports
        String path =  System.getProperty("user.dir") + "//reports//index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("WebDriver Automation Results Report");
        reporter.config().setDocumentTitle("Test Results");

        extentReport = new ExtentReports();
        extentReport.attachReporter(reporter);
        extentReport.setSystemInfo("Tester", "Subash");
        return extentReport;
    }
}
