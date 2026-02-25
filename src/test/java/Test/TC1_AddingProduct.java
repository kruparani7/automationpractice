package Test;

import org.testng.annotations.Test;



import Base.BaseClass;
import Pages.HomePage;
import Pages.ProductPage;
import Pages.ShoppingCart;

public class TC1_AddingProduct extends BaseClass {
	

	
	@Test(groups= {"Regression"})
	
	void perform() {
		
		
		HomePage home=new HomePage(driver);
		home.verifyTitle();
		home.verifyHomeHeading();
		home.selectProduct();
		
		ProductPage product=new ProductPage(driver);
		product.verifyTitle();
		product.clickaddToCart();
		product.verifyMsg();
		product.clickToCart();
		
		ShoppingCart shop=new ShoppingCart(driver);
		shop.verifyTitle();
		
		
		
	}
	
	

}
