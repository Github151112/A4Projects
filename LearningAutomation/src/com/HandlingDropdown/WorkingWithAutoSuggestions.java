package com.HandlingDropdown;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithAutoSuggestions {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.com");
		
		
		
		driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("poha");
		
		Thread.sleep(5000);
//		
//		List<WebElement> allSuggestion = driver.findElements(By.xpath("//div[@class='wM6W7d']"));
//		
//		for(WebElement sug:allSuggestion)
//		{
//			if(sug.getText().contains("calories"))
//			{
//				sug.click();
//				Thread.sleep(2000);
//				break;
//			}
//		}
		
//		Set<Cookie> cookies = driver.manage().getCookies();
//		
//		for(Cookie c:cookies)
//		{
//			System.out.println(c.getName()+"=="+c.getValue());
//		}
		
		driver.manage().deleteAllCookies();
	}

}
