package rahulshettyacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject() {
		String path = System.getProperty("user.dir") + "\\reports\\index.html";// creating folder reports in that file
																				// will create
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Rahul page results");
		reporter.config().setDocumentTitle("Test Results");
		ExtentReports extent = new ExtentReports();// Create ExtentReports object
		// Attach reporter
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Ashwini");
		return extent;
	}
}
