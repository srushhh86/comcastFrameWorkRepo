package CodingStandards;
/** 
 * test class for Contact Module
 * @author srushtimarihal
 */

import org.testng.annotations.Test;

import com.comcast.crm.objectrepository.LoginPage;

import baseclasspackage.BaseClass;

public class SearchContactCodingStandardTest extends BaseClass{
	
	@Test
	public void searchContactTest()
	{
		/*
		 * login()==>navigateContact==>createContact()==verify
		 * 
		 * 
		 */
		LoginPage login=new LoginPage(driver);
		login.logintoPagewithurl("url", "ursername", "pass");
	}

}
