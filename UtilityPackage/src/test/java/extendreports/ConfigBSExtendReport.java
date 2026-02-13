package extendreports;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ConfigBSExtendReport {
	public ExtentReports report;
	@BeforeSuite
	public void configBS()
	{
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvannceReport/report2.html");
		spark.config().setDocumentTitle("CMR Test Sutie Results");
		spark.config().setReportName("CRM Report");
		
		spark.config().setTheme(Theme.STANDARD);
		
		//add environment
		report =new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "windows");
		report.setSystemInfo("BROWSER", "CHROME-100");
	}
	
	@AfterSuite
	public void configAS()
	{
		report.flush();
	}
	@Test
	public void createContact()

	{
		
	ExtentTest test=report.createTest("createContact");
	
	test.log(Status.INFO, "login to app");
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");
	
	if("HDFC".equals("DFC"))
	{
		test.log(Status.PASS, "contact is created");
	}
	else
	{
		test.log(Status.FAIL, "contact is not created");
	
	}

	
	System.out.println("login to app");
	
	
	}

	@Test
	public void createContactwithLogin()

	{
		
	ExtentTest test=report.createTest("createContactwithLogin");
	
	test.log(Status.INFO, "login to app");
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");
	
	if("HDFC".equals("HDFC"))
	{
		test.log(Status.PASS, "contact is created");
	}
	else
	{
		test.log(Status.FAIL, "contact is not created");
	
	}

	
	System.out.println("login to createContactwithLogin");
	
	
	}

	
	@Test
	public void createContactwithPhoneNum()

	{
		
	ExtentTest test=report.createTest("createContactwithPhoneNum");
	
	test.log(Status.INFO, "login to app");
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");
	
	if("HDFC".equals("HDFC"))
	{
		test.log(Status.PASS, "contact is created");
	}
	else
	{
		test.log(Status.FAIL, "contact is not created");
	
	}

	
	System.out.println("login to apcreateContactwithPhoneNump");
	
	
	}

}
