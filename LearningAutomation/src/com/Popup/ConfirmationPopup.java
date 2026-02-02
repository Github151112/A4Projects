package com.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.beust.ah.A;

public class ConfirmationPopup {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//td[text()='Levis Shirt']/..//input[@type='checkbox']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("deleteButton")).click();
		Thread.sleep(3000);
		//driver.switchTo().alert().accept();
		
		System.out.println(driver.switchTo().alert().getText());
		
		driver.switchTo().alert().dismiss();
		
	}

}
