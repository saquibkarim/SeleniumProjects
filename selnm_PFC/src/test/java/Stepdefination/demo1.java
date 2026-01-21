package Stepdefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Browser.browser;
import Page.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class demo1 {
	
	@Given("Open the browser")
	public void open_the_browser() throws Exception {
		browser.openBrowser();
	    
	}

	@When("User enter the URL")
	public void user_enter_the_url() throws Exception {
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
	   
	}

	@Then("User verifies the {string} title")
	public void user_verifies_the_title(String string) throws Exception {
		HomePage.clickOnCreateAccount();
		browser.closeBrowser();
	}



}
