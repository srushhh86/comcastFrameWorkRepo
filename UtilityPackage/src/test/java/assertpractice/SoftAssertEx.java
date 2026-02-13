package assertpractice;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertEx {
	
	@Test
	public void homePageTest(Method mtd)
	{
		System.out.println(mtd.getName() +"Test Start");
		SoftAssert soft=new SoftAssert();
		System.out.println("one");
	

      soft.assertEquals("home", "Home");
	
	System.out.println("two");
	
	

	System.out.println(mtd.getName() +"Test End");
	soft.assertAll();
	
	}
	
	
	
	@Test
	public void verifyLogoHomePageTest(Method mtd)
	{
		System.out.println(mtd.getName() +"Test Start");
		SoftAssert soft=new SoftAssert();
		System.out.println("three");
		
	
	soft.assertTrue(true);
	

	System.out.println("four");
	soft.assertAll();
	
	System.out.println(mtd.getName() +"Test End");
	
	}

}
