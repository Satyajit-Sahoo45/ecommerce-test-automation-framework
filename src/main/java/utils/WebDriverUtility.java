package utils;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public WebDriver driver;
	
	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
	}
	
	public void waitForElement(WebElement element) {
		new WebDriverWait(driver, Duration.ofSeconds(10))
			.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void clickElement(WebElement element) {
		waitForElement(element);
		element.click();
	}
	
	public void sendKeys(WebElement element, String value, boolean action) {
		waitForElement(element);
		element.clear();
		element.sendKeys(value, action ? Keys.ENTER : "");
	}
	
}
