package com.comcast.crm.orgtest;

import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;

import baseclasspackage.BaseClass;
import baseclasspackage.Srushti;


public class CreateOrgModiedListenr extends BaseClass{
	
	@Test
public void main() throws IOException, InterruptedException {
		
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
			
			
			driver.get(url);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			driver.findElement(By.name("user_name")).sendKeys(username);
			driver.findElement(By.name("user_password")).sendKeys(password);
			
			driver.findElement(By.id("submitButton")).click();
			
			//-------------------------------------
			
			
			driver.findElement(By.linkText("Organization")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create')]")).click();
			
			//excel read
			String orgname=eutil.getDataFromExcel("org", 5, 2);
			
			

			
			
			//generate diff organization name
			Random ram=new Random();
			int value = ram.nextInt(10000);
			orgname=orgname+value;
			
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			
			String addres = eutil.getDataFromExcel("org", 1, 5);
					
			
		//add phone number
			
			String phone = eutil.getDataFromExcel("org", 5, 3);
			driver.findElement(By.id("phone")).sendKeys(phone);
			
			
			
			driver.findElement(By.name("ship_street")).sendKeys(addres);
			//click on save
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			
			
			//verify header msg
			
			
			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			if(headerinfo.contains(orgname))
			{
				System.out.println(orgname+"created ");
			}
			else
			{
				System.out.println(orgname+"not created");
			}
			
			//verify 
			
			String orgnameverify = driver.findElement(By.id("mouseArea_Organization Name")).getText();
			if(orgnameverify.contains(orgname))
			{
				System.out.println(orgname+" created ");
			}
			else
			{
				System.out.println(orgname+" created ");
			}
			
			
			String phonetext = driver.findElement(By.id("dtlview_Phone")).getText();
			if(phonetext.equals(phone))
			{
				System.out.println(phone +" is verified");
			}
			else
			{
				System.out.println(phone +" is not verified");
			}
			
			Thread.sleep(5000);
			driver.quit();
			
			
		}

}
