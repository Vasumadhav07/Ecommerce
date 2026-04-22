package Elegance.TestComponents;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Resources.ExtentReportsNG;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;


public class Listeners extends BaseTest  implements ITestListener{
	ExtentReports extent  = ExtentReportsNG. getReport();
	ExtentTest test;
	ThreadLocal <ExtentTest > localextent = new ThreadLocal <ExtentTest >  ();
	
	

	@Override
	public void onTestStart(ITestResult result) {
		test =extent.createTest(result.getMethod().getMethodName()); // this is  the entry of the test (Test entry will create automatically)
		localextent.set(test); //Unique thread id
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		localextent.get().log(Status.PASS, "Test Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		//Screenshot
		localextent.get().fail(result.getThrowable()); // it will show the test where it is failed 
		try {
			driver =(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		String filePath = null;
		try {
			 filePath =getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		localextent.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName() );
	
		
		
		
		
		
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		localextent.get().skip("Test Skipped: " + result.getMethod().getMethodName());
		
	}

	@Override       
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	
		
	}
	

}
