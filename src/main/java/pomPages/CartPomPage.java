package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import utils.ActionsClassUtilities;
import utils.WebDriverUtility;

public class CartPomPage {
	
	public WebDriver driver;
	public WebDriverUtility util;
	private ActionsClassUtilities acu = null;
	
//	Declare
	@FindBy(id = "nav-cart-count")
	private WebElement cartBtn;
	
	@FindBy(xpath = "//input[@value='Proceed to checkout']")
	private WebElement proceedToBuyBtn;
	
	@FindBy(linkText = "Secure checkout")
	private WebElement checkoutHeader;
	
	
//	initialize
	public CartPomPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		util = new WebDriverUtility(driver);
		acu = new ActionsClassUtilities(driver);
	}
	
	
//	utilize
	public WebElement getCartbtn() {
		return cartBtn;
	}
	
	public WebElement getProceedToBuyBtn() {
		return proceedToBuyBtn;
	}
	
	public WebElement getCheckoutHeader() {
		return checkoutHeader;
	}
	
//	actions
	public void moveToCart() {
		acu.performMouseClickAction(getCartbtn());
	}
	
	public void proceedToBuy() {
		acu.performMouseClickAction(getProceedToBuyBtn());
	}
		
	public void validateCheckoutHeader() {
		System.out.println(getCheckoutHeader().getText());
		if(getCheckoutHeader().getText().equals("Secure checkout")) {
			System.out.println("Test Pass Successfully ✅");
		} else {
			System.out.println("Test Fail! ⛔");
		}
	}

}
