package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage extends BasePage{

	public SearchPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//p[contains(text(),'There is no product that matches the search criter')]")
	WebElement txtNoProductFound;
	
	@FindBy(xpath="//div[@class='product-thumb']//h4")
	WebElement txtiphone;
	
	@FindBy(xpath="//i[@class='fa fa-home']")
	WebElement btnHome;
	
	public boolean validSearchResult(String searchItem) {
		return searchItem.equalsIgnoreCase(txtiphone.getText());
	}
	
	public boolean invalidSearchResults() {
		
		return txtNoProductFound.isDisplayed();
	}
	
	public void clickHome() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(btnHome)).click();
		
	}

}
