package com.datadrivenframeworkl;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ReadDataFromProperty {

	static String path = "./src/main/resources/TestData/Data.properties";
	static WebDriver driver;

	public static void main(String[] args) throws IOException {

		String browser = FileUtility.readDataFromProperty(path, "browser");
		String url = FileUtility.readDataFromProperty(path, "url");

		if (browser.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if (browser.equals("edge"))
			driver = new EdgeDriver();
		else if (browser.equals("firefox"))
			driver = new FirefoxDriver();
		else
			System.out.println("invalid browser");

		driver.get(url);

	}

}
