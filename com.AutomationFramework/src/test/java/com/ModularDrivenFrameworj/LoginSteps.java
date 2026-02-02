package com.ModularDrivenFrameworj;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
//		LoginPage lp = new LoginPage(driver);
//		lp.getEmailTextField().sendKeys("uhygtfd");
//		lp.getPasswordTextField().sendKeys("hygfd");
//		lp.getLoginButton().click();
		
		
//		
//		WebElement email = driver.findElement(By.id("email"));
//		driver.navigate().refresh();
//		email.sendKeys("ytrd");
		
		LoginPage lp = new LoginPage(driver);
		WebElement email = lp.getEmailTextField();
		driver.navigate().refresh();
		email.sendKeys("jhgfd");
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		}

}
