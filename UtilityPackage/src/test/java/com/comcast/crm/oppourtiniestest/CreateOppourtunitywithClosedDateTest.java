package com.comcast.crm.oppourtiniestest;

import org.testng.annotations.Test;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOppourtunitywithClosedDateTest {
	
	@Test
	
public void main() throws IOException, InterruptedException {
		
		WebDriver driver=null;
		
		FileUtility fu=new FileUtility();
		WebDriverUtility wtil=new WebDriverUtility();
		ExcelUtility eutil=new ExcelUtility();
		JavaUtility jutil=new JavaUtility();
		
		String browser = fu.getDataFromPropertiesFile("browser");
		if(browser.contains("chrome"))
		{
			driver=new ChromeDriver();
			
		}else if(browser.contains("firefox"))
		{
			driver=new FirefoxDriver();
		}
		
		
		
		String url = fu.getDataFromPropertiesFile("url");
		driver.get(url);
		wtil.maximizepage(driver);
		wtil.waitForPageToLoad(driver);
		
		String username = fu.getDataFromPropertiesFile("username");
		String password = fu.getDataFromPropertiesFile("password");

		
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		
		driver.findElement(By.id("submitButton")).click();
		
		
		
		//organization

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
		

		Thread.sleep(1000);
		//click on oppourtiniy
		
		driver.findElement(By.linkText("Opportunities")).click();
		driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();
		
		String opporutniname = eutil.getDataFromExcel("org", 1, 2);
		opporutniname=opporutniname+jutil.getRandomNumber();
			
		driver.findElement(By.name("potentialname")).sendKeys(opporutniname);
		
		driver.findElement(By.xpath("//img[@title='Select' and @tabindex]")).click();
		
				
		//---------------------
		
		wtil.switchNewBrowserTab(driver, "module=Accounts&");
		driver.findElement(By.id("search_txt")).sendKeys(orgname);
		driver.findElement(By.name("search")).click();	
		driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
		
		wtil.switchNewBrowserTabWithTitle(driver, "module=Potentials");
		Date obj=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String actdate = sim.format(obj);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String requireddate = sim.format(cal.getTime());
		
		System.out.println(requireddate);//ask maam
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='jscal_field_closingdate']")).sendKeys(requireddate);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		
		String oppurnity = driver.findElement(By.id("mouseArea_Opportunity Name")).getText();
		if(oppurnity.contains(opporutniname))
		{
			System.out.println(opporutniname+" is added");
		}
		else
		{
			System.out.println(opporutniname+" is not added");
		}
		
		String orgadded = driver.findElement(By.xpath("//td[@class='dvtCellInfo']/a")).getText();

		if(orgadded.contains(orgname))
		{
			System.out.println(orgname+" is added");
		}
		else
		{
			System.out.println(orgname+" is not added");
		}
		
		Thread.sleep(5000);
		driver.quit();
		
		
		
		
	}

}
