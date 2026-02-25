package Pages;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ShoppingCart {
	WebDriver driver;
	public ShoppingCart(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void verifyTitle() {
		Assert.assertEquals("nopCommerce demo store. Shopping Cart", driver.getTitle());
	}

}
