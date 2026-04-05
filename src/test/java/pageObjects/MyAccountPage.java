package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage{
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement heading;
	
	@FindBy(linkText="Logout")
	WebElement btnLogout;
	
	@FindBy(linkText="Phones & PDAs")
	WebElement btnPhones;
	
	@FindBy(xpath="(//ul[@class='breadcrumb']/li/a)[1]")
	WebElement btnHome;
	
	public boolean isMyAccountDisplayed() {
		try {
		return heading.isDisplayed();
	}
		catch(Exception e) {
			return false;
		}
		
	}
	
	public void clickLogout() {
		btnLogout.click();
	}
	
	public void selectPhones() {
		btnPhones.click();
	}

	public void clickHomeIcon() {
		WebElement btnHome = driver.findElement(By.xpath("(//ul[@class='breadcrumb']/li/a)[1]"));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(btnHome)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnHome);

	}
}
