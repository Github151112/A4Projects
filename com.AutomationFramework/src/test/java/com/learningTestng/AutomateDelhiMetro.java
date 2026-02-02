package com.learningTestng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AutomateDelhiMetro {

	@Test
	public  void delhi() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://delhimetrorail.com/");
		Thread.sleep(3000);
		// click on cross
		WebElement cross = driver.findElement(By.xpath("(//button[@id='buttonDismiss1'])[1]"));
		cross.click();
		Thread.sleep(2000);
		WebElement from = driver.findElement(By.xpath("//input[@id='FromStation']"));
		from.click();
		Thread.sleep(2000);
		WebElement line3 = driver.findElement(By.xpath("//div[text()='Line 3']"));
		line3.click();
		Thread.sleep(2000);
		WebElement station = driver.findElement(By.xpath("//font[text()='DWARKA SECTOR - 11']"));
		station.click();
	}

}
