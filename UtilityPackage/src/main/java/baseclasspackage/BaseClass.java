package baseclasspackage;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepository.HomePage;
import com.comcast.crm.objectrepository.LoginPage;

import ListnerUtitlity.ListenerUtilityEx;

public class BaseClass {

	public DataBaseUtility dbutil=new DataBaseUtility();
	public FileUtility fileutil=new FileUtility();
	public ExcelUtility excelutil=new ExcelUtility();
	public JavaUtility javautil=new JavaUtility();
	public ListenerUtilityEx lisutil=new ListenerUtilityEx();
	public WebDriverUtility webutil=new WebDriverUtility();
	
	
	public WebDriver driver=null;
	//public static WebDriver sdriver=null;
	
	public ExtentSparkReporter spark;
	
	public ExtentReports report;
	
	@BeforeSuite(alwaysRun = true)
	public void configBS() throws SQLException {
		System.out.println("connect to db");
		dbutil.getDBConnection();
		
	}
	
	
	
	
	@BeforeClass(alwaysRun = true)
	public void configBC() throws IOException
	{
		System.out.println("launch browser");
		String browser = fileutil.getDataFromPropertiesFile("browser");
		
		System.out.println(browser);
		if(browser.contains("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.contains("firefox"))
		{
		 driver=new FirefoxDriver();	
		}
		
		//sdriver=driver;
		UtilityClassObject.setDriver(driver);
		
		
		
		
		
	}
	
	@BeforeMethod(alwaysRun = true)
	public void configBM() throws IOException
	{
		System.out.println("login");
		
		String url = fileutil.getDataFromPropertiesFile("url");
		System.out.println(url);

		String username = fileutil.getDataFromPropertiesFile("username");

		String password = fileutil.getDataFromPropertiesFile("password");

		LoginPage lp=new LoginPage(driver);
		lp.logintoPagewithurl(url, username, password);
	}
	
	@AfterMethod(alwaysRun = true)
	public void connfigAM() throws InterruptedException
	{
		System.out.println("logout");
		HomePage hp=new HomePage(driver);
		hp.logout();
	}
	
	@AfterClass(alwaysRun = true)
	public void configAC() throws SQLException
	{
		System.out.println("close browser");
		driver.quit();
		
	}
	
	@AfterSuite(alwaysRun = true)
	public void configAS() throws SQLException
	{
		System.out.println("close database");
		dbutil.closeDBConnection();
		

	}

}
