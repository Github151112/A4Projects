package com.MutipleWindowHandling;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateMyntra {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='Search for "
				+ "products, brands and more']")).sendKeys("shoes",
				Keys.ENTER);
		Thread.sleep(3000);
		driver.findElement(By.xpath(
				"(//a[@href='casual-shoes/hrx+by+hrithik+roshan/hrx-by-"
				+ "hrithik-roshan-unisex-back-to-school-shoes/29553912/buy'])[1]"))
				.click();
		Thread.sleep(3000);
		String parentSessionid = driver.getWindowHandle();
		Set<String> allId = driver.getWindowHandles();

		for (String id : allId) {
			driver.switchTo().window(id);
			if (driver.getTitle().equals(
					"Buy HRX By Hrithik Roshan Unisex Back To School "
					+ "Shoes  - Casual Shoes for Unisex 29553912 | Myntra")) {
				break;
			}
		}

		driver.findElement(By.xpath("//p[text()='7']")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		
		
		
		
	}

}
