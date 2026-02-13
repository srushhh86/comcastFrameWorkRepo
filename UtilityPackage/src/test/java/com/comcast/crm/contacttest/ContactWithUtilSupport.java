package com.comcast.crm.contacttest;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class ContactWithUtilSupport {

public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=null;
		
			FileUtility fu=new FileUtility();
			ExcelUtility eutil=new ExcelUtility();
			JavaUtility jutil=new JavaUtility();
			WebDriverUtility webutil=new WebDriverUtility();
			
			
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
			
			//add organization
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
			
			
			driver.findElement(By.name("ship_street")).sendKeys(addres);
			//click on save
			driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
			
			
			//-------------------------------------
			
			//click on contacts
			
			
			webutil.switchNewBrowserTab(driver, "action=DetailView");
			
			
			Thread.sleep(1000);
			
			
			driver.findElement(By.linkText("Contacts")).click();
			
			driver.findElement(By.xpath("//img[contains(@title,'Create Contact')]")).click();
			
			String lastname = eutil.getDataFromExcel("org", 5, 2);
			lastname=lastname+jutil.getRandomNumber();
			
			driver.findElement(By.name("lastname")).sendKeys(lastname);
			
	
		//	driver.findElement(By.name("account_name")).sendKeys(args);
		
			driver.findElement(By.xpath("//img[@title='Select' and @tabindex]")).click();
			
			webutil.switchNewBrowserTab(driver, "module=Accounts&");
			driver.findElement(By.id("search_txt")).sendKeys(orgname);
			driver.findElement(By.name("search")).click();
			
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
			
			
			
			
			webutil.switchNewBrowserTab(driver, "module=Contacts");
			
			
			
			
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
			
			String organizationname = driver.findElement(By.xpath("//td[@id='mouseArea_Organization Name']/a")).getText();
			
			if(organizationname.contains(orgname))
			{
				System.out.println(orgname+" organization is added");

			}
			else
			{
				System.out.println(orgname+" organization is added");

			}
			Thread.sleep(5000);
			driver.quit();
			
			
		}


}
