package testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import testBase.BaseClass;

public class TC002_SearchProductTest extends BaseClass{
	
	@Test(groups="searchTests", priority=1)
	public void searchValidProduct() {
		homepg.searchItem("iphone");
		Assert.assertTrue(searchpg.validSearchResult("iphone"));
		
	}
	
	@Test(groups="searchTests", priority=2)
	public void searchInvalidProduct() {
		homepg.searchItem("xyz");
		Assert.assertTrue(searchpg.invalidSearchResults());
		
	}
	
	@Test(groups="searchTests", priority=3)
	public void searchWithPartialKeyword() {
		homepg.searchItem("iph");
		Assert.assertTrue(searchpg.validSearchResult("iphone"));
	}
	
	@Test(groups="searchTests", priority=4)
	public void searchValidProductFromValidAcc() {
		homepg.clickMyAccount();
		homepg.clickLogin();
		loginpg.enterEmail(properties.getProperty("email"));
		loginpg.enterPassword(properties.getProperty("password"));
		loginpg.clickSubmit();
		homepg.searchItem("iphone");
		Assert.assertTrue(searchpg.validSearchResult("iphone"));
		
	}
	
	@Test(groups="searchTests", priority=5)
	public void searchInvalidProductFromValidAcc() {
		homepg.searchItem("xyz");
		Assert.assertTrue(searchpg.invalidSearchResults());
		
	}
	
	@Test(groups="searchTests", priority=6)
	public void searchWithPartialKeywordFromValidAcc() {
		homepg.searchItem("iph");
		Assert.assertTrue(searchpg.validSearchResult("iphone"));
	}
}
