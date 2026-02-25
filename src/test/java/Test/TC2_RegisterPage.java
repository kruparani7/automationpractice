package Test;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.google.gson.stream.JsonReader;

import Base.BaseClass;
import Pages.HomePage;
import Pages.RegisterPage;
import utilities.dataReaderFromJson;

public class TC2_RegisterPage extends BaseClass{
	
	
	@Test
	public void registerPage_tc() {
		
		//JSONObject data = dataReaderFromJson.getTestData();
		
		HomePage home=new HomePage(driver);
		home.verifyTitle();
		home.clickRegister();
		
		RegisterPage register=new RegisterPage(driver);
		register.verifyTitle();
		register.verifyRegisterHeading();
		register.genderSelection(p.getProperty("gender"));
		//register.enterFName(data.getString("firstName"));
		register.enterFName("krupa rani");
		register.enterLName("soma");
		register.enterEmail(p.getProperty("email"));
		register.enterComapnyDetails("ecs");
		register.enterPassword(p.getProperty("password"));
		register.RegisterButton();
		register.registerSuccessfulMessage();
		register.clicklogout();
		
		home.verifyTitle();
		
		
	}
	
	

}
