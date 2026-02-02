package com.Frames;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class WorkingWithFrame {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://omayo.blogspot.com/");
		
		//1st way
		//driver.switchTo().frame(0);
		
		//2nd way
		//driver.switchTo().frame("navbar-iframe");
		
		//3rd way1
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@src,'https://www.b')]")));
		
		driver.findElement(By.xpath("//input[@class='ENqPLc']")).sendKeys("yhdbcuhads");
		
		
		//how to switch the driver control from one frame to parent frame
		driver.switchTo().parentFrame();
		
		//if you want to switch directly to the main page from iframe
		driver.switchTo().defaultContent();
		
		
		
		
		
	}

}
