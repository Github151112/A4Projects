package com.learningTestng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class LearningTestNg {
	
	@Test(dependsOnMethods  = "register")
	public void login() {
		Reporter.log("login successfully",true);
	}

	@Test()
	public void register() {
		Reporter.log("Register sucessfully",true);
	}

}
