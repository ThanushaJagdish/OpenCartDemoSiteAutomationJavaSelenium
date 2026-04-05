package pageObjects;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PhonesPage extends BasePage{
	PhonesPage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//div[@class='product-thumb']//div//h4/a")
	List<WebElement> PhonesList;
	
	@FindBy(id="button-cart")
	WebElement addToCart;
	
	public void selectPhone(String name) {
		for(WebElement x:PhonesList) {
			if(x.getText().equalsIgnoreCase(name)) {
				x.click();
				Set<String> windowsSet= driver.getWindowHandles();
				ArrayList<String> windows = new ArrayList<>(windowsSet);
				driver.switchTo().window(windows.get(1));
				addToCart.click();
			}
			else {
				System.out.println("user intented phone is not available");
			}
		}
	}
	
	
}
