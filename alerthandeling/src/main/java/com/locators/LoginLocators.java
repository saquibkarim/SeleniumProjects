package com.locators;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import browser.Browser;

public class LoginLocators extends Browser {

	public static String getAlert1() throws InterruptedException {
		
		WebElement loginButton = driver.findElement(By.name("proceed"));
		loginButton.click();
		Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
		String alertText1 = alert1.getText();
		alert1.accept();
		return alertText1;

	}

	public static String getAlert2() throws InterruptedException {

		
		driver.findElement(By.linkText("Forgot password?")).click();
		
		driver.findElement(By.xpath("//button[@name='next']")).click();

		// Handle second alert
		Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
		String alertText2 = alert2.getText();

		alert2.accept();

		return alertText2;

	}
}
