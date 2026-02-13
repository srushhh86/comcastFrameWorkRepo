package com.comcast.crm.product;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateProductWithDatesTest {
	
public static void main(String[] args) throws IOException, InterruptedException {
		
	    	WebDriver driver=null;
		
			FileUtility fu=new FileUtility();
			ExcelUtility eutil=new ExcelUtility();
			JavaUtility jutil=new JavaUtility();
			WebDriverUtility wutil=new WebDriverUtility();
			
			
			
			String browser = fu.getDataFromPropertiesFile("browser");
			System.out.println(browser);
			if(browser.contains("chrome"))
			{
				driver=new ChromeDriver();
			}
			else if(browser.contains("firefox"))
			{
			 driver=new FirefoxDriver();	
			}
			
			String url = fu.getDataFromPropertiesFile("url");
			String username = fu.getDataFromPropertiesFile("username");
			String password = fu.getDataFromPropertiesFile("password");
			
			
			driver.get(url);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			driver.findElement(By.name("user_name")).sendKeys(username);
			driver.findElement(By.name("user_password")).sendKeys(password);
			
			driver.findElement(By.id("submitButton")).click();
			
			//-------------------------------------
			
			
			driver.findElement(By.linkText("Products")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create')]")).click();
			
			//excel read
			String prodname=eutil.getDataFromExcel("org", 1, 2);
			
			

			
			
			//generate diff organization name
			Random ram=new Random();
			int value = ram.nextInt(10000);
			prodname=prodname+value;
			
			driver.findElement(By.name("productname")).sendKeys(prodname);
			
			//dates
			
			String datetoday = jutil.getSystemDateYYYYDDMM();
			driver.findElement(By.id("jscal_field_sales_start_date")).sendKeys(datetoday);
			
			String requireddate = jutil.getRequiredDateYYYYDDMM(30);
			driver.findElement(By.id("jscal_field_sales_end_date")).sendKeys(requireddate);
			
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			
			Thread.sleep(5000);
			driver.quit();
			
			
		}
		


}
