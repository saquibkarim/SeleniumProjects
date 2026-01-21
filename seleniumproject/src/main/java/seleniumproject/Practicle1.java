package seleniumproject;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practicle1 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		Thread.sleep(2000);
		
		d.navigate().to("https://www.google.com/");
		

	}

}
