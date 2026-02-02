package com.ReleativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class WorkingWithAbove {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
//		WebElement cna = driver.findElement(By.linkText("Create new account"));
//		
//		WebElement forgotPassword = driver.findElement(RelativeLocator.with(By.tagName("a")).above(cna));
//	
//		forgotPassword.click();
		
		WebElement forgotPassword = driver.findElement(By.linkText("Forgotten password?"));
		
		driver.findElement(RelativeLocator.with(By.tagName("a")).below(forgotPassword)).click();
	}

}
