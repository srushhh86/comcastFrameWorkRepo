package com.comcast.crm.contacttest;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateContactWithOrganizationTest {
	

public static void main(String[] args) throws IOException, InterruptedException {
		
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
			
	
			
			
			
			Date d=new Date();
			SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd");
			String startdate = f.format(d);
			
			System.out.println(startdate+" start");
			
			driver.findElement(By.id("jscal_field_support_start_date")).sendKeys(startdate);
			
			driver.findElement(By.id("jscal_field_support_end_date")).clear();
			
			Date d1=new Date();
			SimpleDateFormat f1=new SimpleDateFormat("yyyy-MM-dd");
			String actdat = f1.format(d1);
			Calendar cal = f1.getCalendar();
			cal.add(Calendar.DAY_OF_MONTH, 30);
			String reqDate = f1.format(cal.getTime());
			System.out.println(reqDate +"  new");
			
			Thread.sleep(1000);
			driver.findElement(By.id("jscal_field_support_end_date")).sendKeys(reqDate);
			
		WebElement save = driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]"));
			
			Actions act=new Actions(driver);
			act.moveToElement(save).click().perform();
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
