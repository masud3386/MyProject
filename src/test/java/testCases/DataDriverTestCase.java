package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LogInPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class DataDriverTestCase extends BaseClass {
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "datadriven")
	public void verify_logindriven(String email, String pwd) {
		logger.info("data driven excution has been started");
		try {

			HomePage homepage = new HomePage(driver);
			homepage.clickinMyAccount();
			homepage.clickinLogin();
			LogInPage loginpage = new LogInPage(driver);

			loginpage.login_email(prop.getProperty("email"));
			loginpage.login_password(prop.getProperty("password"));
			loginpage.click_for_login();
		} catch (Exception e) {
			e.getStackTrace();
		}
		logger.info("Excution has been completed");
	}

}
