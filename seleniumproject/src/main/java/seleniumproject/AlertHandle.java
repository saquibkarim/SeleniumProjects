package seleniumproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d = new ChromeDriver();
		d.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);
		WebElement alertbutton=d.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button"));
		alertbutton.click();
		Thread.sleep(4000);
		d.switchTo().alert().accept();
	}

}
