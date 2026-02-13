package assertpractice;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DummYHardAssert {
	
	@Test
	public void homePageTest(Method mtd)
	{
		 Reporter.log(mtd.getName() +"Test Start");
		
		 Reporter.log("one",true);
	
	Assert.assertEquals("Home", "Home");
	
	 Reporter.log("two");
	
	 

	 Reporter.log(mtd.getName() +"Test End");
	
	}
	
	
	
	@Test
	public void verifyLogoHomePageTest(Method mtd)
	{
   Reporter.log(mtd.getName() +"Test Start");

	System.out.println("three");
		
	
	Assert.assertTrue(true);
	

	System.out.println("four");
	
	 Reporter.log(mtd.getName() +"Test End");
	
	}


}
