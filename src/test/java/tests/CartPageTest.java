package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pomPages.CartPomPage;

public class CartPageTest extends BaseClass{
	
	@Test(groups = "cart", dependsOnGroups = "home")
	public void testCart() {
		CartPomPage cpp = new CartPomPage(driver);
		
//		move to cart page
		cpp.moveToCart();
		
//		click on "Proceed to Buy" button
		cpp.proceedToBuy();
		
//		validate the header
		cpp.validateCheckoutHeader();
	}

}
