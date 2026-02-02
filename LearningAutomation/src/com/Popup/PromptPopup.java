package com.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.beust.ah.A;

public class PromptPopup {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//td[text()='Levis Shirt']/..//input[@type='checkbox']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("deleteButton")).click();
		Thread.sleep(3000);
	
		driver.switchTo().alert().sendKeys("i don't like this product");
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
	}

}
