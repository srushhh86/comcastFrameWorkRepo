import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotClass {
	public static void main(String[] args) throws AWTException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("http://49.249.28.218:8888/");
		

		
		Robot rb=new Robot();
	//	driver.findElement(By.id("submitButton").rb.keyPress(KeyEvent.VK_ENTER);
		
		
	}

}
