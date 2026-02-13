package com.comcast.crm.oppourtiniestest;

import java.io.IOException;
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

public class DeleteOppourtintyTest {
public static void main(String[] args) throws IOException, InterruptedException {
		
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
		
		
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Opportunities")).click();
		//search for 
		
		WebElement searchselct = driver.findElement(By.name("search_field"));
		Select sel=new Select(searchselct);
		sel.selectByVisibleText("Opportunity Name");
		driver.findElement(By.name("search_text")).sendKeys(opporutniname);
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		
		Thread.sleep(2000);

		driver.findElement(By.name("selected_id")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value=\"Delete\"])[2]")).click();
		
		
		driver.switchTo().alert().accept();
		
		
		
		String nooppourntiy = driver.findElement(By.xpath("//span[@class='genHeaderSmall']")).getText();
		if(nooppourntiy.contains("No Opportunity Found"))
		{
			System.out.println(nooppourntiy+" is deleted");
		}
		else
		{
			System.out.println(nooppourntiy+" is not deleted");
		}
		
//		String orgadded = driver.findElement(By.xpath("//td[@class='dvtCellInfo']/a")).getText();
//
//		if(orgadded.contains(orgname))
//		{
//			System.out.println(orgname+" is added");
//		}
//		else
//		{
//			System.out.println(orgname+" is not added");
//		}
		
		Thread.sleep(5000);
		driver.quit();
		
		
		
		
	}


}
