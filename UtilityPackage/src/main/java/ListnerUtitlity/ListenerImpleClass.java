package ListnerUtitlity;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import baseclasspackage.Srushti;

public class ListenerImpleClass implements ITestListener,ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		
		
		System.out.println("report configuration");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("report backup");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("----"+result.getMethod().getMethodName()+"start   --");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("----"+result.getMethod().getMethodName()+"---end ----");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String tsname = result.getMethod().getMethodName();
		TakesScreenshot ts=(TakesScreenshot) Srushti.sdriver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		String time=new Date().toString().replace(" ", "_").replace(":", "_");
		try {
			FileUtils.copyFile(src, new File("./Screenshots/"+tsname+time+".png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
	}

	@Override
	public void onFinish(ITestContext context) {
	
	}
	

}
