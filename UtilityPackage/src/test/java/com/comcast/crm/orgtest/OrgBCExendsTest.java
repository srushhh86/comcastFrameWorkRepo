package com.comcast.crm.orgtest;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;

import baseclasspackage.Srushti;

public class OrgBCExendsTest extends Srushti{
	
	@Test(groups="smok")
public void main() throws IOException, InterruptedException {
		
			

			
			//-------------------------------------
			
			
			driver.findElement(By.linkText("Organizations")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create')]")).click();
			
			//excel read
			String orgname=excelutil.getDataFromExcel("org", 5, 2);
			
			

			orgname=orgname+javautil.getRandomNumber();
			
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			
			String addres = excelutil.getDataFromExcel("org", 1, 5);
					
			
		//add phone number
			
			String phone = excelutil.getDataFromExcel("org", 5, 3);
			driver.findElement(By.id("phone")).sendKeys(phone);
			
			
			
			driver.findElement(By.name("ship_street")).sendKeys(addres);
			//click on save
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			
			
			//verify header msg
			
			Thread.sleep(5000);
			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			
			System.out.println(headerinfo);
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

		
			
			
		}

	
	
	
	@Test(groups="smoke")
	public void OrgWithType() throws IOException, InterruptedException {
	
			
			
				
			
		
			driver.findElement(By.linkText("Organizations")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create')]")).click();
			
			//excel read
			String orgname=excelutil.getDataFromExcel("org", 1, 2);
			
			

			
			
				orgname=orgname+javautil.getRandomNumber();
			
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			
			String addres = excelutil.getDataFromExcel("org", 1, 5);
					
			
			//add industry type
			
			WebElement industry = driver.findElement(By.name("industry"));
			Select sel=new Select(industry);
			String indus = excelutil.getDataFromExcel("org", 3, 3);
			System.out.println(indus);
			sel.selectByVisibleText(indus);
			
			WebElement type = driver.findElement(By.name("accounttype"));
			Select se1=new Select(type);
			String typeact = excelutil.getDataFromExcel("org", 3, 4);
			System.out.println(typeact);
			se1.selectByVisibleText(typeact);
			
			
			
			
			driver.findElement(By.name("ship_street")).sendKeys(addres);
			//click on save
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			
			
			//verify header msg
			
			Thread.sleep(5000);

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
				System.out.println(orgname+"created ");
			}
			else
			{
				System.out.println(orgname+"created ");
			}
			

			
		}
		
}
