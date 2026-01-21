package Locator;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import Browser.browser;

public class CreateAccountPageLocators extends browser{
	
	@FindAll(@FindBy(tagName="input"))
	public
	List<WebElement> inputs;
	
	@FindAll(@FindBy(xpath="//div[@id='recommend_text']/table/tbody/tr"))
	public
	List<WebElement> list;

}
