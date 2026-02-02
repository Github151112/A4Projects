package com.learningxpath;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithXPathByAtttribute {

	public static void main(String[] args) throws InterruptedException, AWTException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
		Thread.sleep(3000);
		WebElement mic = driver.findElement(By.xpath("//div[@aria-label='Search by voice']"));
		mic.click();

		Robot r = new Robot();
		
		for (int i = 0; i < 3; i++) {
			Thread.sleep(3000);
			r.keyPress(KeyEvent.VK_TAB);
		}

		r.keyPress(KeyEvent.VK_ENTER);
		
		
	}

}
