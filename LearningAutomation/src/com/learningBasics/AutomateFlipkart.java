package com.learningBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateFlipkart {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		
		WebElement searchTextField = driver.findElement(By.xpath("//input[@class='lNPl8b']"));
		searchTextField.sendKeys("iphone");
		WebElement searchButton = driver.findElement(By.xpath("//button[@aria-label='Search for Products, Brands and More']"));
		searchButton.click();
		
	}

}
