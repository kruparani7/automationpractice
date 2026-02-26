package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ShoppingCart {
	WebDriver driver;
	public ShoppingCart(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void verifyTitle() {
		Assert.assertEquals("nopCommerce demo store. Shopping Cart", driver.getTitle());
	}

}
