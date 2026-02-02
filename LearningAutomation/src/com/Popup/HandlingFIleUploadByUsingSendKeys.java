package com.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFIleUploadByUsingSendKeys {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		Thread.sleep(3000);
		driver.findElement(By.id("resume"))
				.sendKeys("C:\\Users\\AMAN SINGH\\Downloads\\Fleetx-JD-Quality-Assurance.pdf");
	}

}
