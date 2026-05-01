package pomPages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WebDriverUtility;

public class HomePomPage {
	
	public WebDriver driver;
	public WebDriverUtility util;
	
//	Declare
	@FindBy(id = "twotabsearchtextbox")
	private WebElement SearchBox;
	
	@FindBy(id = "nav-search-submit-button")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//div[@role='listitem' and @class='sg-col-4-of-4 sg-col-20-of-24 "
			+ "s-result-item s-asin sg-col-16-of-20 sg-col sg-col-12-of-12 s-widget-spacing-small "
			+ "sg-col-8-of-8 sg-col-12-of-16']")
	private List<WebElement> searchItems;
	
	
//	Initialize
	public HomePomPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		util = new WebDriverUtility(driver);
	}
	
	
//	Utilize
	public WebElement getSearchBox() {
		return SearchBox;
	}
	
	public WebElement getSearchBtn() {
		return searchBtn;
	}
	
	public List<WebElement> getSearchItems() {
		return searchItems;
	}
	
}
