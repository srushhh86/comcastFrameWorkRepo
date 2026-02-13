package listenerImplementspractice;

import static org.testng.Assert.assertEquals;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseclasspackage.Srushti;

@Listeners(ListnerUtitlity.ListenerImpleClass.class)
public class InvoiceTest extends Srushti {
	@Test
	public void CreateInvoiceTest()
	{
		System.out.println(" execute createinvoicetest");
		String title = driver.getTitle();
		Assert.assertEquals(title, "Login");
		
		System.out.println("step-1");
		
	}
	
	@Test
	public void CreateInvoicewithContactTest()
	{
		System.out.println(" execute CreateInvoicewithContactTest");
		System.out.println("step-1");
	}
	
	

}
