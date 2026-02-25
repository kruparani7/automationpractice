package Test;

import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.HomePage;
import Pages.LoginPage;

public class TC3_LoginPage extends BaseClass{
	
	@Test(groups= {"Regression","Sanity"})
	public void login() {
		HomePage home=new HomePage(driver);
		home.verifyTitle();
		home.clickLogin();
		
		LoginPage login=new LoginPage(driver);
		login.verifyTitle();
		login.verifyHeading();
		login.verifyheading1();
		login.emailInput(p.getProperty("email"));
		login.pwdInput(p.getProperty("password"));
		login.clickLogin();
		
	}

}
