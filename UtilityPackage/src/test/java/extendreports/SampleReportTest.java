package extendreports;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest {
	
	//public ExtentSparkReporter spark;
	public 	static   ExtentReports report;
	
	@BeforeSuite(alwaysRun = true)
	public void configBs()
	{

	   
	   ExtentSparkReporter spark=new ExtentSparkReporter("./AdvannceReport/report8.html");
		spark.config().setDocumentTitle("CMR Test Sutie Results");
		spark.config().setReportName("CRM Report");
		
		spark.config().setTheme(Theme.STANDARD);
		
		//add environment
		report =new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "windows");
		report.setSystemInfo("BROWSER", "CHROME-100");
	   
		
	
		
	}
	
	@AfterSuite(alwaysRun = true)
	public void configAS()
	{
		report.flush();
	}
	@Test
	public void createContactTest()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("http://49.249.28.218:8888/");
		
		
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		
		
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
			test.addScreenCaptureFromBase64String(src,"errorfile");
		
		}

		
	}

}
