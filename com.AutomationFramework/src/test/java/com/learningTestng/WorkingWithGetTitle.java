package com.learningTestng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class WorkingWithGetTitle {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		String actualTitle = driver.getTitle();
		String expectedTitle = "Facebook – log in or sign u";
		//Assert.assertEquals(actualTitle,expectedTitle);
		
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualTitle,expectedTitle);
		driver.findElement(By.id("email")).sendKeys("hgf");
		s.assertAll();
		
		
		
		
		
		
		
		

		
	}
}
