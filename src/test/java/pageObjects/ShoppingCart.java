package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCart extends BasePage{
	public ShoppingCart(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//div[@class='table-responsive']/table/tbody/tr")
	List<WebElement> tableRows;
	
	public void updateProdQuantityInCart(String prod, String qty) {
		for(WebElement x: tableRows) {
			String prodNameText = x.findElement(By.xpath("./td[2]")).getText().replace("*", "").trim();
			if(prodNameText.equalsIgnoreCase(prod)) {
				WebElement inputQty = x.findElement(By.xpath("./td[4]//input"));
				WebElement btnSubmit = x.findElement(By.xpath("./td[4]//button[@type='submit']"));
				inputQty.clear();
				inputQty.sendKeys(qty);
				btnSubmit.click();
				break;
			}
		}
	}
	
	 

}
