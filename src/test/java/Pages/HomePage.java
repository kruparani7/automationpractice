package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//h2[contains(text(),\"Welcome to our store\")]")
	WebElement heading;
	
	@FindBy(xpath="//a[contains(text(),\"Apple MacBook Pro\")]")
	WebElement linkpro;
	
	@FindBy(xpath="//a[contains(text(),\"Register\")]")
	WebElement Registerbutton;
	
	@FindBy(xpath="//a[contains(text(),\"Log in\")]")
	WebElement loginButton;
	
	
	
	
	public void verifyHomeHeading() {	
		Assert.assertTrue(heading.isDisplayed());
	}
	
	public void verifyTitle() {
		String title=driver.getTitle();
		Assert.assertEquals(title, "nopCommerce demo store. Home page title");
	}
	
	public void selectProduct() {
		linkpro.click();
	}
	
	public void clickRegister() {
		Registerbutton.click();
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	

}
