package testBase;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.SearchPage;
import pageObjects.ShoppingCart;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;   //log4j
public class BaseClass {
	public static WebDriver driver;
	public static HomePage homepg;
	public static LoginPage loginpg;
	public static MyAccountPage myAccpg;
	public static SearchPage searchpg;
	public static ShoppingCart shoppingCartPg;
	public Logger logger;
	public Properties properties;
	@BeforeClass()
	//@Parameters({"os","browser"})
	public void setUp() throws IOException {
		logger=LogManager.getLogger(this.getClass());//Log4j
		driver = new ChromeDriver();
//		switch(br.toLowerCase()) {
//		case "chrome": driver = new ChromeDriver(); break;
//		case "edge": driver = new EdgeDriver(); break;
//		case "firefox":driver = new FirefoxDriver(); break;
//		default: System.out.println("invalid driver"); return;
//		}
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		properties = new Properties();
		properties.load(file);
		
		driver.manage().window().maximize();
		driver.get(properties.getProperty("appURL"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@BeforeMethod
	public void setupPages() {
	    homepg = new HomePage(driver);
	    loginpg = new LoginPage(driver);
	    myAccpg = new MyAccountPage(driver);
	    searchpg = new SearchPage(driver);
	    shoppingCartPg = new ShoppingCart(driver);
	}
	
	
	@AfterMethod(onlyForGroups="searchTests")
	public void clearSearch() {
		homepg.clearSearchBox();
	}
	
	@AfterMethod(onlyForGroups="Cart", alwaysRun = true)
	public void emptyCart() {
		try {
			homepg.clearCart();
		}
		catch(Exception e) {
			System.out.println("cart could not be cleared due to"+ e.getMessage());
		}
	}
	
	
	@AfterClass(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}
	
	public String generateRandomString() {
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String generateRandomNumeric() {
		String generatedNum = RandomStringUtils.randomNumeric(10);
		return generatedNum;
	}
	
	public String generateRandomAlphaNum() {
		String str = RandomStringUtils.randomAlphabetic(4);
		String num = RandomStringUtils.randomNumeric(3);
		return (str+"*"+num);
	}

}
