package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseClass;
import pomPages.HomePomPage;
import utils.ActionsClassUtilities;

public class HomePageTest extends BaseClass {
	
	@Test(groups = "home", dependsOnGroups = "login")
	public void testHomePage() {
		
		ActionsClassUtilities action = new ActionsClassUtilities(driver);
		
		HomePomPage hpp = new HomePomPage(driver);
		
		WebElement searchBoxField = hpp.getSearchBox();
		searchBoxField.sendKeys("samsung mobile");
		
		action.performMouseClickAction(hpp.getSearchBtn());
		
		List<WebElement> searchItems = hpp.getSearchItems();
		searchItems.get(2).findElement(By.xpath(".//button[@aria-label='Add to cart']")).click();
		
		
	}
	
}
