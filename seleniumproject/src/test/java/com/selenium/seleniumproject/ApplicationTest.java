package com.selenium.seleniumproject;

import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ApplicationTest {
	@Test
	public void sample() {
		WebDriver d = (WebDriver) new ChromeDriver();
		d.get("https://www.google.com/");
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Google"));
		d.manage().window().maximize();
	}

}
