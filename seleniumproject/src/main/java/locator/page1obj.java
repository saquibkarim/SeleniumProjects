package locator;

import org.openqa.selenium.By;

import Browser.browser;

public class page1obj extends browser {
	static By logo =By.xpath("/html/body/div[1]/div/div[2]/a/img");
	
	@FindBy(xpath="/html/body/div[1]/div/div[2]/a/img")
	WebElement logoimg;
	
	@FindAll(@FindBy(tagName="a"))
	List<WebElement> links;

}
