package com.comcast.crm.orgtest;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

import ListnerUtitlity.ListenerUtilityEx;
import baseclasspackage.BaseClass;
import baseclasspackage.Srushti;

@Listeners(ListnerUtitlity.ModifiedListenerImplClass.class)

public class CreateOrganizationWithIndustryTypeTest  extends Srushti{
	
	@Test
	
	public void abc() throws IOException, InterruptedException {
		
	//	WebDriver driver=null;
		
			FileUtility fu=new FileUtility();
			ExcelUtility eutil=new ExcelUtility();
			
			UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
			
		
			//url=new URL(url);
			//driver.navigate().to(url);
		
			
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
			
			
			
			//verify header msg
			
			
//			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//			if(headerinfo.contains(orgname))
//			{
//				System.out.println(orgname+"created ");
//			}
//			else
//			{
//				System.out.println(orgname+"not created");
//			}
//			
//			//verify 
//			
//			String orgnameverify = driver.findElement(By.id("mouseArea_Organization Name")).getText();
//			if(orgnameverify.contains(orgname))
//			{
//				System.out.println(orgname+"created ");
//			}
//			else
//			{
//				System.out.println(orgname+"created ");
//			}
//			
			
			Thread.sleep(5000);
		
			
			
		}
		

}
