package com.learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithId {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
		WebElement emailTextField = driver.findElement(By.id("email"));
		emailTextField.sendKeys("789456123");
		
		WebElement passwordTextField = driver.findElement(By.id("pass"));
		passwordTextField.sendKeys("jhgfdsfghj");
		
		WebElement loginButton = driver.findElement(By.name("login"));
		loginButton.click();
		
	}

}
