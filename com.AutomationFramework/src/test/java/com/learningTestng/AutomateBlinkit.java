package com.learningTestng;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AutomateBlinkit {

	@Test
	public void blinkit() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/s/?q=vegetables");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()='Detect my location']")).click();
		Thread.sleep(5000);
		String productName = "//div[@class='tw-text-300 tw-font-semibold tw-line-clamp-2']";
		List<WebElement> vegetables = driver.findElements(By.xpath(productName));
		for (WebElement veg : vegetables) {
			String name = veg.getText();
			String pricexpath = "//div[text()='" + name + "']/../../..//div[@class='tw-text-200 tw-font-semibold']";
			String price = driver.findElement(By.xpath(pricexpath)).getText();
			System.out.println(name + "===>" + price);
		}

	}

}
