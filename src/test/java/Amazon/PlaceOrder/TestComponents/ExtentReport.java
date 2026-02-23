package Amazon.PlaceOrder.TestComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	
	public static ExtentReports getReport() {
		
	ExtentSparkReporter extent = new ExtentSparkReporter(System.getProperty("user.dir")+"//reports//index.html");
	extent.config().setReportName("Automation Test");
	ExtentReports report = new ExtentReports();
	report.attachReporter(extent);
	return report;
	
	}

}