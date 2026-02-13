package listenerImplementspractice;


import org.testng.Assert;
import org.testng.annotations.Test;

import baseclasspackage.BaseClass;



public class ActiveSim {
	
	@Test(retryAnalyzer = ListnerUtitlity.RetryImpClass.class)
	public void CreateInvoiceTest()
	{
		System.out.println(" execute createinvoicetest");
		 Assert.assertEquals("", "Login");
		
		System.out.println("step-1");
		
	}
	
	@Test(retryAnalyzer = ListnerUtitlity.RetryImpClass.class)
	public void CreateInvoicewithContactTest()
	{
		System.out.println(" execute CreateInvoicewithContactTest");
		System.out.println("step-1");
	}
	


}
