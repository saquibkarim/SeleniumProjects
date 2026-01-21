package alerthandeling;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.locators.LoginLocators;

import browser.Browser;

public class ApplicationTest {
    static WebDriver driver;

	@BeforeClass
	  public void setUp() {
		Browser.openBrowser();
    }
	
	@Test(priority = 1)
	public void test() throws InterruptedException {
		String text1= LoginLocators.getAlert1();
		Assert.assertEquals(text1, "Please enter a valid user name");
	}
	@Test(priority = 2)
	public void test1() throws InterruptedException {
		String text2 = LoginLocators.getAlert2();
		Assert.assertEquals(text2, "Please enter your email ID");
	}
	
	@AfterClass
	 public void closeBrowser() {
		Browser.closeWindow();
	}

}
