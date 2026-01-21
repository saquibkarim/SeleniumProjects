package TestCase;
import org.openqa.selenium.bidi.module.Browser;

import Browser.browser;
import Page.CreateAccountPage;
import Page.HomePage;


public class BrowserDemo {

	public static void main (String[]args) throws Exception {
		browser.openBrowser();
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus"); //use here webpage title
		
		HomePage.clickOnCreateAccount();
		
		CreateAccountPage.enterData("Enter your full name", "Saquib Karim");
		CreateAccountPage.enterData("Enter Rediffmail ID", "Saquibkarim");
		CreateAccountPage.clickOnAvalableButton("Check availability");
//		browser.closeBrowser();
		
		
	
		
//		browser.closeBrowser();
		
	}
}
