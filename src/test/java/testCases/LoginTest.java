package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LogInPage;
import testBase.BaseClass;

public class LoginTest extends BaseClass {
	@Test(groups = { "Sanity", "master" })
	public void Verifylogin() {
		logger.info("My test case excution has been started");

		HomePage homepage = new HomePage(driver);
		homepage.clickinMyAccount();
		homepage.clickinLogin();
		logger.info("excution was click in myaccount");
		LogInPage loginpage = new LogInPage(driver);

		loginpage.login_email(prop.getProperty("email"));
		loginpage.login_password(prop.getProperty("password"));
		loginpage.click_for_login();
		logger.info("login credentials has been entered");
		logger.info("Excution has been completed");

	}

}
