package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ActionsClassUtilities;
import utils.WebDriverUtility;

public class LoginPomPage {
	
	public WebDriver driver;
	public WebDriverUtility util;
	private ActionsClassUtilities acu = null;
	

//	declare
	@FindBy(xpath = "//div[@id='nav-link-accountList']/a")
	private WebElement LoginBtn;
	
	@FindBy(id = "ap_email_login")
	private WebElement PhoneTF;
	
	@FindBy(xpath = "//span[@id = 'continue']//span[@id='continue-announce']")
	private WebElement ContinueBtn;
	
	@FindBy(id = "ap_password")
	private WebElement PasswordTF;
	
	@FindBy(id = "signInSubmit")
	private WebElement SingInBtn;
	
//	initialize
	public LoginPomPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		util = new WebDriverUtility(driver);
		acu = new ActionsClassUtilities(driver);
	}
	
	
	
//	utilize
	public WebElement getLoginBtn() {
		return LoginBtn;
	}
	
	public WebElement getPhoneTextField() {
		return PhoneTF;
	}
	
	public WebElement getContinueBtn() {
		return ContinueBtn;
	}
	
	public WebElement getPassword() {
		return PasswordTF;
	}
	
	public WebElement getSignInBtn() {
		return SingInBtn;
	}
	
	public void login(String phoneno, String Password) {
		acu.performMouseClickAction(getLoginBtn());
		getPhoneTextField().sendKeys(phoneno);
		acu.performMouseClickAction(getContinueBtn());
		getPassword().sendKeys(Password);
		acu.performMouseClickAction(getSignInBtn());
	}
}
