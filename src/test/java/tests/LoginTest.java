package tests;

import java.util.Map;

import org.testng.annotations.Test;

import base.BaseClass;
import dataProviders.TestDataProvider;
import pomPages.LoginPomPage;
import utils.ActionsClassUtilities;

public class LoginTest extends BaseClass {
	
	@Test(groups = "login", dataProvider = "excelData", dataProviderClass = TestDataProvider.class)
	public void testLogin(Map<String, String> data) {
	
	//	create Login Page POM object
		LoginPomPage lpp = new LoginPomPage(driver);
		
		lpp.login(data.get("phoneno"), data.get("password"));
		
		
	}
	
}
