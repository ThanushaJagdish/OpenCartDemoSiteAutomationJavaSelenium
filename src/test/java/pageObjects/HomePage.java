package pageObjects;

import java.time.Duration;
import java.util.List;

import org.checkerframework.checker.formatter.qual.ReturnsFormat;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement lnkMyAcoount;
	
	@FindBy(linkText="Register")
	WebElement lnkRegister;
	
	@FindBy(linkText="Login")
	WebElement lnkLogin;
	
	@FindBy(name="search")
	WebElement txtSearchBox;
	
	@FindBy(xpath="(//i[@class='fa fa-search'])[1]")
	WebElement btnSearchBtn;
	
	@FindBy(xpath="//div[@class='product-thumb transition']")
	List<WebElement> listOfProd;
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	WebElement alertProductAddedMessage;
	
	@FindBy(xpath="//span[@id='cart-total']")
	WebElement cartMessage;
	
	@FindBy(id="cart-total")
	WebElement btnCart;
	
	@FindBy(xpath="//table[@class='table table-striped']//tbody/tr")
	List<WebElement> tableCart;
	
	@FindBy(xpath="//strong[normalize-space()='View Cart']")
	WebElement btnViewCart;
	
	@FindBy(css="p[class='text-center']")
	WebElement msgCartEmpty;
	
	public void clickMyAccount() {
		lnkMyAcoount.click();
	}
	
	public void clickRegister() {
		lnkRegister.click();
	}
	
	public void clickLogin() {
		lnkLogin.click();	}
	
	public void searchItem(String item) {
		txtSearchBox.sendKeys(item);
		btnSearchBtn.click();
	}
	
	public void clearSearchBox() {
		txtSearchBox.clear();
	}
	
	public void addTheProdToCart(String prodName, int qty){
		for(WebElement product:listOfProd) {
			String name = product.findElement(By.xpath(".//h4")).getText();
			//System.out.println(name);
			if(name.equalsIgnoreCase(prodName)) {
				//System.out.println("inside if");
				for(int i=1; i<=qty; i++) {
				product.findElement(By.xpath(".//button//span")).click();
				}
			}
		}
	}
	
	public String addedProductPrice(String prodName) {
		for(WebElement product:listOfProd) {
			String name = product.findElement(By.xpath(".//h4")).getText();
			if(name.equalsIgnoreCase(prodName)) {
				String Text = product.findElement(By.xpath(".//p[@class='price']")).getText();
				String fullpriceStr = Text.split("\n")[0];
				//System.out.println(fullpriceStr);
				String priceStr = fullpriceStr.replace("$", "").trim();
				//System.out.println(priceStr);
				return priceStr;
				//return Double.parseDouble(priceStr);
			}
		}
		return "";
	}
	
	public boolean productAddedMsg(String name) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String msg = wait.until(ExpectedConditions.visibilityOf(alertProductAddedMessage)).getText();
		String finalmsg = msg.split("\n")[0];
		//String msg = alertProductAddedMessage.getText();
		//System.out.println(finalmsg);
		//System.out.println("Success: You have added "+name+" to your shopping cart!");
		return finalmsg.equals("Success: You have added "+name+" to your shopping cart!");
	}
	
	public boolean cartMsg(String prodqty, String price) {
		String msg = cartMessage.getText();
		//System.out.println(msg);
		//System.out.println(prodqty+" item(s) - $"+price+"");
		return msg.equals(prodqty+" item(s) - $"+price+"");
	}
	
	public void clickCart() {
		btnCart = driver.findElement(By.id("cart-total"));
		btnCart.click();
	}
	
	public int verifyRowForAddedProduct(String prod) {
		int count = 0;
		for(WebElement x: tableCart) {
			String prodName = x.findElement(By.xpath("./td[2]")).getText();
			if(prodName.equalsIgnoreCase(prod)) {
				count++;
		}
		}
		return count;
	}
	
	public boolean verifyProductNameAndQtyInCart(String prod, int qty) {
		for(WebElement x: tableCart) {
			String prodName = x.findElement(By.xpath("./td[2]")).getText();
			int prodQty = Integer.parseInt(x.findElement(By.xpath("./td[3]")).getText().replace("x", ""));
			if(prodName.equalsIgnoreCase(prod) && prodQty==qty) {
				return true;
			}
		}
		return false;
	}
	
	public void clearCart() {
		btnCart = driver.findElement(By.id("cart-total"));
		if(!tableCart.isEmpty()) {
			for(WebElement x: tableCart) {
				if(!x.isDisplayed()) {
					btnCart.click();
				}
				x.findElement(By.xpath("./td[5]")).click();
			}
		}
	}
	
	public void removeProductFromCart(String prod) {
		for(WebElement x: tableCart) {
			String prodName = x.findElement(By.xpath("./td[2]")).getText();
			if(prodName.equalsIgnoreCase(prod)) {
				x.findElement(By.xpath("./td[5]")).click();
			}
		}
	}
	
	public boolean verifyCartEmptyMsg() {
		btnCart = driver.findElement(By.id("cart-total"));
		btnCart.click();
		return(msgCartEmpty.getText().equals("Your shopping cart is empty!"));
	}
	
	public void clickViewCart() {
		btnCart = driver.findElement(By.id("cart-total"));
		btnCart.click();
		btnViewCart.click();
	}
	
	
	
}
