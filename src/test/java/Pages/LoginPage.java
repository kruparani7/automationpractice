package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//h1[contains(text(),\"Welcome, Please Sign In!\")]")
	WebElement heading;
	
	@FindBy(xpath="//h2[contains(text(),\"Returning Customer\")]")
	WebElement heading1;
	
	@FindBy(xpath="//label[contains(text(),\"Email:\")]")
	WebElement emailHeading;
	
	@FindBy(xpath="//input[@id='Email']")
	WebElement emailinput;
	
	@FindBy(xpath="//label[contains(text(),\"Password:\")]")
	WebElement pwdHeading;
	
	@FindBy(xpath="//input[@id='Password']")
	WebElement pwdInput;
	
	@FindBy(xpath="//button[contains(text(),\"Log in\")]")
	WebElement loginButton;
	
	
	
	public void verifyTitle() {
		String title=driver.getTitle();
		Assert.assertEquals(title, "nopCommerce demo store. Login");
	}
	
	public void verifyHeading() {
		heading.isDisplayed();
	}
	
	public void verifyheading1() {
		heading1.isDisplayed();
	}
	
	
	public void emailInput(String email) {
		emailHeading.isDisplayed();
		emailinput.sendKeys(email);
	}
	
	public void pwdInput(String pwd) {
		pwdHeading.isDisplayed();
		pwdInput.sendKeys(pwd);
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	

}
