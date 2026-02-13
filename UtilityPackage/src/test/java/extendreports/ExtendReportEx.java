package extendreports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReportEx {
	@Test
	public void createContact()

	{
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvannceReport/report1.html");
	spark.config().setDocumentTitle("CMR Test Sutie Results");
	spark.config().setReportName("CRM Report");
	
	spark.config().setTheme(Theme.STANDARD);
	
	//add environment
	ExtentReports report =new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("OS", "windows");
	report.setSystemInfo("BROWSER", "CHROME-100");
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
	report.flush();
	System.out.println("login to app");
	
	
	}
	
	

}
