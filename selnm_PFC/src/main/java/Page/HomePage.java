package Page;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Browser.browser;

public class HomePage extends browser {
	static Locator.HomepageLocator homePageLocator;
	
	public static String clickOnCreateAccount() throws InterruptedException {
		Locator.HomepageLocator homePageLocator = PageFactory.initElements(driver, Locator.HomepageLocator.class);
	
		wait.until(ExpectedConditions.visibilityOf(homePageLocator.logoimg));
		List<WebElement> links = homePageLocator.links;
		for(WebElement link : links) {
			if(link.getText().equalsIgnoreCase("Create Account")) {
				link.click();
				break;
			}
			
		}
		Thread.sleep(2000);
		return driver.getCurrentUrl();
	}

}
