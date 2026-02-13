package com.comcast.crm.orgtest;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;

public class OrgUsignAssert {

@Test
	
	public void abc() throws IOException, InterruptedException {
		
		WebDriver driver=null;
		
			FileUtility fu=new FileUtility();
			ExcelUtility eutil=new ExcelUtility();
			
			
			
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
		
			//url=new URL(url);
			//driver.navigate().to(url);
		
			driver.get(url);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			driver.findElement(By.name("user_name")).sendKeys(username);
			driver.findElement(By.name("user_password")).sendKeys(password);
			
			driver.findElement(By.id("submitButton")).click();
			
			//-------------------------------------
			
			
			driver.findElement(By.linkText("Organizations")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create')]")).click();
			
			//excel read
			String orgname=eutil.getDataFromExcel("org", 1, 2);
			
			

			
			
			//generate diff organization name
			Random ram=new Random();
			int value = ram.nextInt(10000);
			orgname=orgname+value;
			
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			
			String addres = eutil.getDataFromExcel("org", 1, 5);
					
			
			//add industry type
			
			WebElement industry = driver.findElement(By.name("industry"));
			Select sel=new Select(industry);
			String indus = eutil.getDataFromExcel("org", 3, 3);
			System.out.println(indus);
			sel.selectByVisibleText(indus);
			
			WebElement type = driver.findElement(By.name("accounttype"));
			Select se1=new Select(type);
			String typeact = eutil.getDataFromExcel("org", 3, 4);
			System.out.println(typeact);
			se1.selectByVisibleText(typeact);
			
			
			
			
			driver.findElement(By.name("ship_street")).sendKeys(addres);
			//click on save
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			

			
			//verify header using hard assert
			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		boolean status = headerinfo.contains(orgname);
		Assert.assertTrue(status);
		
		//Assert.assertEquals(true, status);
			//verify 

		String orgnameverify = driver.findElement(By.id("mouseArea_Organization Name")).getText();
     SoftAssert soft=new SoftAssert();
      soft.assertEquals(orgname, orgnameverify);
			
			Thread.sleep(5000);
			driver.quit();
			
			
		}
		
}
