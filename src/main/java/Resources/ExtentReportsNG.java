package Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsNG {
	
	
	public static ExtentReports getReport() {
		
		String path = System.getProperty("user.dir") + "/reports/index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Automation");
		reporter.config().setDocumentTitle("EdgeElagance Automation Results");
		ExtentReports extent =new ExtentReports();
		extent .attachReporter(reporter);
		extent.setSystemInfo("Tester", "Vasudevan");
		return extent;
		
	}

}
