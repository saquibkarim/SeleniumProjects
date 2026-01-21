package seleniumproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Framehandling {
static void FramehandlingByNameOrId(WebDriver driver)throws InterruptedException{
	driver.get("https://demo.guru99.com/selenium/deprecated.html");
	Thread.sleep(3000);
	driver.switchTo().frame("packageListFrame");
	WebElement link = driver.findElement(By.xpath("/html/body/div[2]/ul/li[1]/a"));
	link.click();
	driver.switchTo().defaultContent();
}
static void Secondframehandling(WebDriver driver) throws InterruptedException {
	driver.get("https://demo.guru99.com/selenium/deprecated.html");
	Thread.sleep(3000);
	driver.switchTo().frame(1);
	WebElement link = driver.findElement(By.xpath("/html/body/div/ul/li[1]/a"));
	link.click();
	driver.switchTo().defaultContent();

}
static void Thridframehandling(WebDriver driver) throws InterruptedException {
	driver.get("https://demo.guru99.com/selenium/deprecated.html");
	Thread.sleep(3000);
	driver.switchTo().frame("classFrame");
	WebElement link = driver.findElement(By.xpath("/html/body/div[3]/table/tbody[2]/tr[2]/td[1]/a"));
	link.click();
	driver.switchTo().defaultContent();
}
public static void main(String[] args) {
	WebDriver driver =new ChromeDriver();
	try {
	FramehandlingByNameOrId(driver);
	Secondframehandling(driver);
	Thridframehandling(driver);

	}
	catch(InterruptedException e) {
		e.printStackTrace();
	}
	driver.close();
	
}

}
