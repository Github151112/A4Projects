package com.webdrivermethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class gempunditcom {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.gempundit.com/");
		WebElement Gemstones = driver.findElement(By.xpath("//a[@class='level0 menu_homepage']"));
		Thread.sleep(2000);
		Actions a = new Actions(driver);
		a.moveToElement(Gemstones).perform();
		Thread.sleep(2000);
		a.click(driver.findElement(By.linkText("Emerald (Panna Stone)"))).perform();

	}

}