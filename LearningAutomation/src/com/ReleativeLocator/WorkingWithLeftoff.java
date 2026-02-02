package com.ReleativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class WorkingWithLeftoff {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement login = driver.findElement(By.linkText("Log in"));
//		
//		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(login)).click();
		
		driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(login)).click();
		
		
		
	}

}
