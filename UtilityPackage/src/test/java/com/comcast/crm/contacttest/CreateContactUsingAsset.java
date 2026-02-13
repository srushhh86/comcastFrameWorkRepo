package com.comcast.crm.contacttest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateContactUsingAsset {
	

	@Test
public  void main() throws IOException, InterruptedException {
		
		WebDriver driver=null;
		
			FileUtility fu=new FileUtility();
			ExcelUtility eutil=new ExcelUtility();
			JavaUtility jutil=new JavaUtility();
			
			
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
			
			driver.findElement(By.linkText("Contacts")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create Contact')]")).click();
			
			String lastname = eutil.getDataFromExcel("org", 5, 2);
			lastname=lastname+jutil.getRandomNumber();
			
			driver.findElement(By.name("lastname")).sendKeys(lastname);
			
			
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			//verify
			
			
			String header = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			if(header.contains(lastname))
			{
				System.out.println(lastname+" contact is created");
			}
			else
			{
				System.err.println(lastname+"not  contact is created");
			}
			
			String lasttextfield = driver.findElement(By.id("mouseArea_Last Name")).getText();
			if(lasttextfield.contains(lastname))
			{
				System.out.println(lastname+" contact is created");
			}
			else
			{
				System.err.println(lastname+"not  contact is created");
			}
			
			
			
			
			
			Thread.sleep(5000);
			driver.quit();
			
			
		}


}
