package ListnerUtitlity;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

import baseclasspackage.BaseClass;
import baseclasspackage.Srushti;

public class ModifiedListenerImplClass implements ITestListener,ISuiteListener{

	public 	static   ExtentReports report;
	public ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		
		
		System.out.println("report configuration");
		String time=new Date().toString().replace(" ", "_").replace(":", "_");
		
		 ExtentSparkReporter spark=new ExtentSparkReporter("./AdvannceReport/report"+time+".html");
			spark.config().setDocumentTitle("CMR Test Sutie Results");
			spark.config().setReportName("CRM Report");
			
			spark.config().setTheme(Theme.STANDARD);
			
			//add environment
			report =new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("OS", "windows");
			report.setSystemInfo("BROWSER", "CHROME-100");
		   
		
			
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("report backup");
		report.flush();
	}

	
	//onteststart execute before each testcase
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("----"+result.getMethod().getMethodName()+"start   --");
		
		 test=report.createTest(result.getMethod().getMethodName());
		 UtilityClassObject.setTest(test);
		 test.log(Status.INFO, result.getMethod().getMethodName()+"--started--");
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("----"+result.getMethod().getMethodName()+"---end ----");
		
		 test.log(Status.PASS, result.getMethod().getMethodName()+"--completed--");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String tsname = result.getMethod().getMethodName();
		
		TakesScreenshot ts=(TakesScreenshot) UtilityClassObject.getDriver();
		String src=ts.getScreenshotAs(OutputType.BASE64);
		
		
		String time=new Date().toString().replace(" ", "_").replace(":", "_");
		test.addScreenCaptureFromBase64String(src,tsname+"_"+time);
		
		 test.log(Status.FAIL, result.getMethod().getMethodName()+"--failed--");

	}
}
