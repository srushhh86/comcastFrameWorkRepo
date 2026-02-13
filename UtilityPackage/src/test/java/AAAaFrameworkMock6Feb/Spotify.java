package AAAaFrameworkMock6Feb;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.junit.rules.ExpectedException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Spotify {
	@Test(dataProvider = "getData")
	public void sportifyrun(String singername) throws InterruptedException, EncryptedDocumentException, IOException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
 	driver.get("https://open.spotify.com/");
 	driver.findElement(By.xpath("//span[text()='Log in']")).click();		
		driver.findElement(By.id("username")).sendKeys("srushtipm86@gmail.com");
		
		driver.findElement(By.xpath("//span[text()='Continue']")).click();
	
		
		
	//	driver.get("https://open.spotify.com/search");
		
		Thread.sleep(500);
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='What do you want to play?' and @type='search'] "));
		wait.until(ExpectedConditions.visibilityOf(searchbar));
		searchbar.sendKeys(singername,Keys.ENTER);
		

		
		
		Thread.sleep(500);
		
		driver.findElement(By.xpath("//button[contains(@class,'banner-close-button ot-close-icon')]")).click();
	
		Thread.sleep(500);
		
		driver.findElement(By.xpath("(//a[text()='Artists']/ancestor::div[@id='searchPage']/descendant::span[text()='"+singername+"'])[1]")).click();
	

		WebElement elem = driver.findElement(By.xpath("//h2[text()='Popular']"));
		Actions act=new Actions(driver);
		act.scrollToElement(elem).perform();
		
		List<WebElement> listsongs = driver.findElements(By.xpath("//div[contains(@class,'lkqOvzjBxm0err2b standalone-ellipsis-one-line')]"));
	
		 List<WebElement> nooflisteners = driver.findElements(By.xpath("//div[contains(@class,'gX_DSx2u_rsB8O6i')]"));
		
		 ExcelUtilityEx excel=new ExcelUtilityEx();
		
		for (int i = 0; i < listsongs.size(); i++) {
		    excel.setDatBackToExcel(singername, i, 0, listsongs.get(i).getText());
		    excel.setDatBackToExcel(singername, i, 1, nooflisteners.get(i).getText());
		}

//
	driver.findElement(By.xpath("//span[contains(@class,'aAaVRma6hMYX3VTJ')]")).click();
		driver.findElement(By.xpath("//span[text()='Log out']")).click();
		
		Thread.sleep(5000);
		driver.quit();
		
		
	}
	
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException
	{ 
		
		ExcelUtilityEx excel=new ExcelUtilityEx();
		int count = excel.getRowCount("SingersSheet");
		
		Object[][] obj=new Object[count][1];
		
		
		
		for(int i=0;i<count;i++)
		{
			obj[i][0]= excel.getDataFromExcel("SingersSheet", i, 0);
			System.out.println(obj[i][0]);
		}
		return obj;
		
	}

}
