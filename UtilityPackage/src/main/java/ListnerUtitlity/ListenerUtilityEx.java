package ListnerUtitlity;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

import baseclasspackage.Srushti;

public class ListenerUtilityEx  implements ITestListener {

	WebDriverUtility util=new WebDriverUtility();
	
	@Override
	public void onTestSuccess(ITestResult result) {
		
		System.out.println("sucess mentioned");
		
		System.out.println(result.getName());
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("failure   runnned --------");
		WebDriver driver = ((Srushti) result.getInstance()).driver;

		
		System.out.println(result.getName());
		
		System.out.println(result.getInstance().getClass().getMethods());

		TakesScreenshot ts=(TakesScreenshot)driver;
		File sc=ts.getScreenshotAs(OutputType.FILE);
		File des=new File("./Screenshots/fail.png");
		try {
			FileHandler.copy(sc, des);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		System.out.println("skipped");
		
	}
	
	
	
	

}
