package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_CartTest extends BaseClass{
	
	@Test(priority=1, groups="Cart", dataProvider="cartData", dataProviderClass = DataProviders.class)
	public void addProductTocartFromHomePage(String item, int quantity, int newQuantity) {
		homepg.clickMyAccount();
		homepg.clickLogin();
		loginpg.enterEmail(properties.getProperty("email"));
		loginpg.enterPassword(properties.getProperty("password"));
		loginpg.clickSubmit();
		myAccpg.clickHomeIcon();
		String qtyStr = String.valueOf(quantity);
		String price = homepg.addedProductPrice(item);
		
		homepg.addTheProdToCart(item, quantity);
		
		logger.info("clicked add to cart");
		//check the message prompt
		Assert.assertTrue(homepg.productAddedMsg(item));
		logger.info("product added message is matching");
		Assert.assertTrue(homepg.cartMsg(qtyStr, price));
		logger.info("cart message is matching");
		
		//click cart icon
		homepg.clickCart();
		
		//check if one row for the product then check the name and qty
		if(homepg.verifyRowForAddedProduct(item)==1) {
			Assert.assertTrue(homepg.verifyProductNameAndQtyInCart(item, quantity));
		}
		
		logger.info("comparison of product name and qty done");
	}
	
	@Test(priority=2, groups="Cart", dataProvider="cartData", dataProviderClass = DataProviders.class)
	public void removeProductFromCart(String item, int quantity, int newQuantity) {
		homepg.addTheProdToCart(item, quantity);
		Assert.assertTrue(homepg.productAddedMsg(item));
		logger.info("item re-added");
		homepg.clickCart();
		homepg.removeProductFromCart(item);
		logger.info("item removed");
		
		int prodRow = homepg.verifyRowForAddedProduct(item);
		Assert.assertTrue(prodRow==0);
		logger.info("item record is 0");
		Assert.assertTrue(homepg.verifyCartEmptyMsg());
		logger.info("cart empty verified");
	}
	
	@Test(priority=3, groups="Cart", dataProvider="cartData", dataProviderClass = DataProviders.class)
	public void updateCart(String item, int quantity, int newQuantity) {
		homepg.addTheProdToCart(item, quantity);
		Assert.assertTrue(homepg.productAddedMsg(item));
		logger.info("item re-added");
		homepg.clickViewCart();
		String newQtyString = String.valueOf(newQuantity);
		shoppingCartPg.updateProdQuantityInCart(item, newQtyString);
		logger.info("quantity updated");
		homepg.clickCart();
		if(homepg.verifyRowForAddedProduct(item)==1) {
			Assert.assertTrue(homepg.verifyProductNameAndQtyInCart(item, newQuantity));
		}
		logger.info("quantity updation verified");
		
	}
}
