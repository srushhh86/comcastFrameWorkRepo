package extendreports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class PracticeExtendReportEx {
	@Test
	public void report()
	{
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvannceReport/test.html");
		
		spark.config().setDocumentTitle("abc");
		spark.config().setReportName("xyz");
		spark.config().setTheme(Theme.DARK);
		
		ExtentReports report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "macos");
		
		
		ExtentTest test=report.createTest("PracticeExtendReportE");
		test.log(Status.PASS, "hi");
		
		report.flush();
		
		
	}

}
