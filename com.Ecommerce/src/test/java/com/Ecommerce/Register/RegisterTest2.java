package com.Ecommerce.Register;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.GenriceUtility.BaseTest;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.RegisterPage;

public class RegisterTest2 extends BaseTest {

	@DataProvider(name = "RegisterData")
	public Object[][] getRegisterData() throws EncryptedDocumentException, IOException {
		return e.getMultipleDataFromExcel(EXCELPATH, REG_SHEET);
	}

	@Test(dataProvider = "RegisterData")
	public void registerFunctionality(String firstName, String lastName, String email, String passsword) {

		LandingPage lp = new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp = new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName, lastName, email, passsword);

	}

}
