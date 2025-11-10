package RahulShettyAcademy.TestComponents;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import RahulShettyAcademy.resources.ExtentReporterNG;

public class MyListeners extends BaseTest implements ITestListener{
	
	
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal();
	
	public  void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test); // assign a quique thread id (ErrorValidationTest) to "test" 
	}

		  
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Passed");
	}

	  
	public void onTestFailure(ITestResult result) {
		extentTest.get().log(Status.FAIL, "Test Failed");
		extentTest.get().fail(result.getThrowable());
		String filePath=null;
		
		try {
			driver = (WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(), driver);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
		
		
	}

		  
	public void onTestSkipped(ITestResult result) {
		
	}

		 
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

		  
	public void onTestFailedWithTimeout(ITestResult result) {
		onTestFailure(result);
	}

		  
	public void onStart(ITestContext context) {
		
	}

		  
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
