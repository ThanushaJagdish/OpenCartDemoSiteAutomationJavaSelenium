package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass{
	
	@Test
	public void validLogin() {
		homepg.clickMyAccount();
		homepg.clickLogin();
		loginpg.enterEmail(properties.getProperty("email"));
		loginpg.enterPassword(properties.getProperty("password"));
		loginpg.clickSubmit();
		
		Assert.assertTrue(myAccpg.isMyAccountDisplayed());
	}
	
	@Test
	public void loginWithInvalidPassword() {
		homepg.clickMyAccount();
		homepg.clickLogin();
		loginpg.enterEmail(properties.getProperty("email"));
		loginpg.enterPassword(generateRandomAlphaNum());
		loginpg.clickSubmit();
		
		Assert.assertTrue(loginpg.isInvalid());
	}
	
	@Test
	public void loginWithBlankFields() {
		homepg.clickMyAccount();
		homepg.clickLogin();
		loginpg.enterEmail(" ");
		loginpg.enterPassword(" ");
		loginpg.clickSubmit();
		
		Assert.assertTrue(loginpg.isInvalid());
	}
	
	

}
