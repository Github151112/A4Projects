package com.Ecommerce.GenriceUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		String name = result.getMethod().getMethodName();
		String time = WebDriverUtility.getCurrentDateTime();
		String screenshotname = name + time;
		TakesScreenshot t = (TakesScreenshot) BaseTest.sdriver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/FaliedScreenshot/" + screenshotname + ".png");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
