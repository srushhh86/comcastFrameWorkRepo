package com.comcast.crm.orgtest;

import org.testng.annotations.Test;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepository.CreatingOrganizationPage;
import com.comcast.crm.objectrepository.HomePage;
import com.comcast.crm.objectrepository.LoginPage;
import com.comcast.crm.objectrepository.OrganizationInfo;
import com.comcast.crm.objectrepository.OrganizationPage;

public class DeleteOrgTest {
	
	@Test

	public void main() throws IOException, InterruptedException {
		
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
			LoginPage lp=new LoginPage(driver);
			
			lp.logintoPage(username, password);
			
			//-------------------------------------
			
		
			
			
			//step 2:navigate to organization
			HomePage hp=new HomePage(driver);
		//	hp.navigateToCampaginPage();
			Thread.sleep(1000);
			hp.getOrgLink().click();
			
			
			//step 3:click on "create organization" button
			
			OrganizationPage cnp=new OrganizationPage(driver);
			cnp.getCreateNewOrg().click();
			
			
			//step 4:enter all the details and create new organization
			
			String orgname = eutil.getDataFromExcel("org", 3, 2)+jutil.getRandomNumber();
			String address = eutil.getDataFromExcel("org", 1, 5);
			
		//	String industry = eutil.getDataFromExcel("org", 3, 3);
			
		//	String type = eutil.getDataFromExcel("org", 3, 4);
			
			CreatingOrganizationPage cnop=new CreatingOrganizationPage(driver);
			cnop.createOrg(orgname, address);
			
			// create with indiustry and type
			
		//	cnop.createorgWithIndustryType(orgname, industry, type, address);
		
			
			Thread.sleep(1000);
			//go back to organization
			hp.getOrgLink().click();
			
			//search for organization
			cnp.getSearchfortext().sendKeys(orgname);
			wutil.selectElementbyVisibleText(cnp.getOrgnamedropdown(), "Organization Name");
			cnp.getSearchbutton().click();
			
			//in dynamic web tale select and delete org
			
			
			//driver.findElement(By.xpath("//a[text()='"+orgname+"']/ancestor::tr[@class='lvtColData']/descendant::a[text()='del']")).click();
			
			
			
	//		driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../td[8]/a[text()='del']")).click();
			
			Thread.sleep(1000);
				
	//	driver.findElement(By.xpath("//a[text()='"+orgname+"' and @title='Organizations']/ancestor::tr[@class='lvtColData']/descendant::a[text()='del']")).click();	
			
//		driver.findElement(By.xpath("//a[text()='"+orgname+"' and @title='Organizations']/../../td[8]/a[text()='del']")).click();	
		
			
			
	//	driver.findElement(By.xpath("//a[text()='"+orgname+"' and @title='Organizations']/../../td[8]/a[text()='del']")).click();	
		
			
			//not working
		driver.findElement(By.xpath("//a[text()='"+orgname+"' and @title='Organizations']/ancestor::tr[@class='lvtColData']/descendant::a[text()='del']")).click();
		//logout
		//	hp.logout();
			
		
		//driver.findElement(By.xpath("//a[text()='"+orgname+"' and @title='Organizations']/../following-sibling::td[5]/a[text()='del']")).click();
		
		
		Thread.sleep(5000);
			driver.quit();
			
			
		}


}
