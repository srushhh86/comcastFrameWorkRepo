package orderofexecution;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public  WebDriver driver=null;
	

	@Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	public void configBC(@Optional("chrome")String brow) throws IOException
	{
		System.out.println("launch browser");
		String browser = brow;
		
		System.out.println(browser);
		if(brow.contains("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.contains("firefox"))
		{
		 driver=new FirefoxDriver();	
		}

			
		
	}

	@AfterClass(alwaysRun = true)
	public void configAM() throws IOException
	{
		driver.quit();
			
		
	}

}
