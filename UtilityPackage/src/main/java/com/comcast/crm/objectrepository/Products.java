package com.comcast.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Products {
	

	WebDriver driver;
	public Products(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getAddproductlink() {
		return addproductlink;
	}

	@FindBy(xpath="//img[contains(@alt,'Create Product')]")
	private WebElement addproductlink;
	
	@FindBy(name="search")
	private WebElement search;

}
