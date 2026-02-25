package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class RegisterPage {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;	
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(xpath="//h1[contains(text(),\"Register\")]")
	WebElement RegisterHeading;
	
	@FindBy(xpath="//label[contains(text(),\"Gender:\")]")
	WebElement gender;
	
	@FindBy(xpath="//input[@id='gender-male']")
	WebElement male;
	
	@FindBy(xpath="//input[@id='gender-female']")
	WebElement female;
	
	@FindBy(xpath="//label[contains(text(),\"First name:\")]")
	WebElement fnameheading;
	
	@FindBy(xpath="//input[@id='FirstName']")
	WebElement fnameValue;
	
	@FindBy(xpath="//label[contains(text(),\"Last name:\")]")
	WebElement lnameheading;
	
	@FindBy(xpath="//input[@id='LastName']")
	WebElement lnameValue;
	
	@FindBy(xpath="//label[contains(text(),\"Email:\")]")
	WebElement emailheading;
	
	@FindBy(xpath="//input[@name='Email']")
	WebElement emailValue;
	
	@FindBy(xpath="//h2[contains(text(),\"Company Details\")]")
	WebElement companyDetailsheading;
	
	@FindBy(xpath="//label[contains(text(),\"Company name:\")]")
	WebElement companyNameheading;
	
	@FindBy(xpath="//input[@id='Company']")
	WebElement companyNameValue;
	
	@FindBy(xpath="//h2[contains(text(),\"Your Password\")]")
	WebElement youPwdheading;
	
	@FindBy(xpath="//label[contains(text(),\"Password:\")]")
	WebElement pwdheading;
	
	@FindBy(xpath="//input[@id='Password']")
	WebElement pwdValue;
	
	@FindBy(xpath="//label[contains(text(),\"Confirm password:\")]")
	WebElement cnfrmpwdheading;
	
	@FindBy(xpath="//input[@id='ConfirmPassword']")
	WebElement cnfrmpwdValue;
	
	@FindBy(xpath="//button[contains(text(),\"Register\")]")
	WebElement RegisterButton;
	
	@FindBy(xpath="//div[contains(text(),\"Your registration completed\")]")
	WebElement registersuccessfull;
	
	@FindBy(xpath="//a[contains(text(),\"Log out\")]")
	WebElement logout;
	
	
	
	
	
	public void verifyTitle() {
		String title=driver.getTitle();
		Assert.assertEquals(title, "nopCommerce demo store. Register");
	}
	
	public void verifyRegisterHeading() {
		RegisterHeading.isDisplayed();
	}
	
	
	public void genderSelection(String gen) {
		
		gender.isDisplayed();
		
	if(gen.equalsIgnoreCase("male")) {
			
			male.click();
			
		}
		else {
			female.click();
		}
		
	}
	
	public void enterFName(String fname) {
		fnameheading.isDisplayed();
		fnameValue.sendKeys(fname);
	}
	
	public void enterLName(String lname) {
		lnameheading.isDisplayed();
		lnameValue.sendKeys(lname);
	}
	
	public void enterEmail(String email) {
		emailheading.isDisplayed();
		emailValue.sendKeys(email);
	}
	
	public void enterComapnyDetails(String companyname) {
		companyDetailsheading.isDisplayed();
		companyNameheading.isDisplayed();
		companyNameValue.sendKeys(companyname);
	}
	
	
	public void enterPassword(String pwd) {
		youPwdheading.isDisplayed();
		pwdheading.isDisplayed();
		pwdValue.sendKeys(pwd);
		cnfrmpwdheading.isDisplayed();
		cnfrmpwdValue.sendKeys(pwd);
	}
	
	public void RegisterButton() {
		RegisterButton.click();
	}
	
	public void registerSuccessfulMessage() {
		
		Assert.assertEquals("Your registration completed", registersuccessfull.getText());
	}
	
	public void clicklogout() {
		
		logout.click();
		
	}
	
	
	
	
	

}
