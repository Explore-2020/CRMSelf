package ListenerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.generalutilities.ConfigBaseClass;

public class ListenerImplementationClass implements ITestListener, ISuiteListener {

	@Override
	public void onStart(ISuite suite) // Here we need to do Report configuration
	{
		Reporter.log("Report configuration", true);

		ISuiteListener.super.onStart(suite);
	}

	@Override
	public void onFinish(ISuite suite) {

		Reporter.log("Report Backup", true);

		ISuiteListener.super.onFinish(suite);
	}

	@Override
	public void onTestStart(ITestResult result) {

		Reporter.log("============" + result.getMethod().getMethodName() + " EXECUTION STARTED");
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		Reporter.log("============" + result.getMethod().getMethodName() + " SUCCESS ");

		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {

		String testcasename = result.getMethod().getMethodName();
		Reporter.log("============" + testcasename + " FAILURE ");

		Date d = new Date();
		String newDate = d.toString().replace(" " , "_").replace(":", "_");
		
		TakesScreenshot ts = (TakesScreenshot)ConfigBaseClass.sdriver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShots/"+testcasename+newDate+".png");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		Reporter.log("============" + result.getMethod().getMethodName() + " SKIPPED ",true);
		
	}

}
