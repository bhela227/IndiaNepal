package tests;

import org.testng.annotations.Test;

import pages.LoginPage;

import org.testng.Assert;

public class LoginTest extends BaseTest{
	
	
	@Test
	public void usernameField() {
		
		LoginPage loginpage = new LoginPage(driver);
		
		loginpage.enterUsername("standard_user");
		loginpage.enterPassword("secret_sauce");
		loginpage.clicklogin();
		String actualTitle = loginpage.getProductsTitle();
		 Assert.assertEquals(actualTitle, "Products");
		
		
		
		
	}
	

	
	
		
	
	}

