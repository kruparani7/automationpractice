package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@id='add-to-cart-button-4']")
	WebElement addToCart;
	
	@FindBy(xpath="//p[contains(text(),\"The product has been added to your \")]")
	WebElement msg;
	
	@FindBy(xpath="//a[contains(text(),\"shopping cart\")]")
	WebElement clickToCartLink;
	
	
	public void verifyTitle() {
		Assert.assertEquals("nopCommerce demo store. Apple MacBook Pro", driver.getTitle());
	}
	
	public void clickaddToCart() {
		addToCart.click();
	}
	
	public void verifyMsg() {
		Assert.assertTrue(msg.isDisplayed());
		
	}
	
	public void clickToCart() {
		clickToCartLink.click();
	}
	
	

}
