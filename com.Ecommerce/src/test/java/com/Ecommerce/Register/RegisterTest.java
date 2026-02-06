package com.Ecommerce.Register;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Ecommerce.GenriceUtility.BaseTest;
import com.Ecommerce.GenriceUtility.CustomListener;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.RegisterPage;

@Listeners(CustomListener.class)
public class RegisterTest extends BaseTest {

	@DataProvider(name = "RegisterData")
	public Object[][] getRegisterData() {
		Object[][] data = new Object[3][4];

		data[0][0] = "anand";
		data[0][1] = "kumar";
		data[0][2] = "ankdfrfefjvjgcdiuytfradefwrgregtrtnd456@gmail.com";
		data[0][3] = "anand123";

		data[1][0] = "ammit";
		data[1][1] = "kumar";
		data[1][2] = "amdjdefrffuvfbheyfoiuygyidwferatawrgtt456@gmail.com";
		data[1][3] = "amit123";

		data[2][0] = "nitesh";
		data[2][1] = "kumar";
		data[2][2] = "ndshfefdffjhthijgiuutesfrgtesh456@gmail.com";
		data[2][3] = "niteshs123";

		return data;
	}

	@Test(dataProvider = "RegisterData",groups = "ST")
	public void registerFunctionality(String firstName, String lastName, String email, String passsword) {

		LandingPage lp = new LandingPage(driver);
		lp.getRegisterLink().click();
		SoftAssert s = new SoftAssert();
		s.assertEquals(driver.getTitle(), "Demo Web Shop. Register");
		RegisterPage rp = new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName, lastName, email, passsword);
		s.assertAll();

	}

}
