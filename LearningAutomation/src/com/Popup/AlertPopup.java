package com.Popup;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertPopup {

	public static void main(String[] args) throws InterruptedException {

		
		
		
		       WebDriver driver = new ChromeDriver();
		       driver.manage().window().maximize();
		      driver.get("https://omayo.blogspot.com/");

		        Thread.sleep(5000);
		       Actions a = new Actions(driver);
		       a.doubleClick(driver.findElement(By.xpath("//button[@ondblclick='dblclickAlert()']"))).perform();
		       Thread.sleep(5000);
		        Alert b = driver.switchTo().alert();
		         b.accept();
	}

}
