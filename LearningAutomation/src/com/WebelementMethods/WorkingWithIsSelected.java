package com.WebelementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithIsSelected {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");

		WebElement email = driver.findElement(By.id("Email"));

		if (email.isEnabled())
			email.sendKeys("598415648@gmail.com");
		else
			System.out.println("text field is disabled");

		WebElement checbox = driver.findElement(By.id("RememberMe"));
		checbox.click();
		if (checbox.isSelected())
			System.out.println("checkbox is already selected");
		else
			checbox.click();

	}

}
