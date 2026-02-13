package assertpractice;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void homePageTest(Method mtd)
	{
		System.out.println(mtd.getName() +"Test Start");
		
		String expecttitle="Home page";
		WebDriver driver=new ChromeDriver();
		driver.get("http://49.249.28.218:8888/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		
		
	String acttitle = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
	
//	if(acttitle.trim().equals(expecttitle))
//	{
//		System.out.println(expecttitle+"page is verified ==PASS");
//	}
//	else
//	{
//		System.out.println(expecttitle+"page is not verified == FAILED");
//	}
	
	
	Assert.assertEquals(acttitle, expecttitle);
	
	
	driver.close();
	System.out.println(mtd.getName() +"Test End");
	
	}
	
	
	
	@Test
	public void verifyLogoHomePageTest(Method mtd)
	{
		System.out.println(mtd.getName() +"Test Start");
	
		WebDriver driver=new ChromeDriver();
		driver.get("http://49.249.28.218:8888/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		
		
	boolean logoenabled = driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
	
//	if(logoenabled)
//	{
//		System.out.println("logo is verified ==PASS");
//	}
//	else
//	{
//		System.out.println("logo is not verified == FAILED");
//	}
	
	Assert.assertTrue(logoenabled);
	
	driver.close();
	System.out.println(mtd.getName() +"Test End");
	
	}

}
