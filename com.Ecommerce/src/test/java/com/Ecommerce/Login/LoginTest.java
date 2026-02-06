package com.Ecommerce.Login;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.GenriceUtility.BaseTest;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.LoginPage;

public class LoginTest extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws EncryptedDocumentException, IOException {
		return e.getMultipleDataFromExcel(EXCELPATH, LOGINSHEET);
	}

	@Test(dataProvider = "loginData",groups = "FT")
	public void automateLogin(String email, String password) {
		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Login", "login page is displayed");
		LoginPage ll = new LoginPage(driver);
		ll.automateLoginFunctionality(email, password);
		Assert.assertEquals(ll.getLogoutLink().isDisplayed(), true);
	}

}
