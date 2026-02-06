package com.learningTestng;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfiguartionAnnotation {

	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("before suite", true);
	}

	@BeforeTest
	public void beforetest() {
		Reporter.log("before test", true);
	}

	@BeforeClass
	public void beforeClass() {
		Reporter.log("before class", true);
	}

	@BeforeMethod
	public void beforemethod() {
		Reporter.log("before method", true);
	}

	@Test
	public void test1() {
		Reporter.log("test script 1", true);
	}
	
	@Test
	public void test2() {
		Reporter.log("test script 2", true);
	}

	@AfterMethod
	public void aftermethod() {
		Reporter.log("after method", true);
	}

	@AfterClass
	public void afterclass() {
		Reporter.log("after class", true);
	}

	@AfterTest
	public void aftertest() {
		Reporter.log("after test", true);
	}

	@AfterSuite
	public void aftersuite() {
		Reporter.log("after suite", true);
	}

}
