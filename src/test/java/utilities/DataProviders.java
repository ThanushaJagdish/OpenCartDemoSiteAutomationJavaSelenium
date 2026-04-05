package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name = "cartData")
	public Object[][] getData() {
	    return new Object[][] {
	        {"iPhone", 1, 2}
	    };
	}

}
