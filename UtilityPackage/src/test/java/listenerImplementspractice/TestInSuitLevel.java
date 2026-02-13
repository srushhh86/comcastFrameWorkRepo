package listenerImplementspractice;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseclasspackage.Srushti;

public class TestInSuitLevel extends Srushti{
	
	@Test
	public void CreateInvoiceTest()
	{
		System.out.println(" execute createinvoicetest");
		String title = driver.getTitle();
		AssertJUnit.assertEquals(title, "Login");
		
		System.out.println("step-1");
		
	}
	
	@Test
	public void CreateInvoicewithContactTest()
	{
		System.out.println(" execute CreateInvoicewithContactTest");
		System.out.println("step-1");
	}

}
