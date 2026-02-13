package com.comcast.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

import baseclasspackage.Srushti;
/**
 * @author srushtimarihal
 * Contains Login page Elements and business library like login()
 */
public class LoginPage extends Srushti{
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
	 this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//input[@name='user_name']")
	private WebElement username;
	
	

	@FindBy(xpath ="//input[@name='user_password']")
	private WebElement password;
	
// using findall //autohealing
	@FindAll({@FindBy(id="submitButton"),@FindBy(xpath = "(//input[@value='Login'])[2]")})
	private WebElement loginbutton1;
	
	
	@FindBys({@FindBy(id="submitButton"),@FindBy(xpath = "(//input[@value='Login'])[2]")})
	private WebElement loginbutton;

	
	
	//actions
	/**
	 * 
	 * @param user
	 * @param pass
	 */
	public void logintoPage(String user,String pass)
	{
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbutton.click();
	}
	/**
	 * login to application based on username , url and password
	 * @param url
	 * @param user
	 * @param pass
	 */
	
	public void logintoPagewithurl( String url,String user,String pass)
	{
	//	webutil.waitForPageToLoad(driver);
		driver.get(url);
		
		webutil.maximizepage(driver);
	//	maximizepage(driver);
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbutton.click();
	
	}
	
	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}

}
