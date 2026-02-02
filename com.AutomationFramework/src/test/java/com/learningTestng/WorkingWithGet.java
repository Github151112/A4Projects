package com.learningTestng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WorkingWithGet {

	@Test
	public void main() {

		// to launch the browser
		WebDriver driver = new ChromeDriver();
		// launch the web application
		driver.get("https://www.zomato.com");

	}

}
