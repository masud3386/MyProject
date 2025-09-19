package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class RegistrationTest extends BaseClass{
	
	@Test(groups = { "regression","master"})
	public void completRegistration() {
		logger.info("*****completRegistration started*******");
		
		HomePage homepage=new HomePage(driver);
		homepage.clickinMyAccount();
		logger.info("myaccount was clicked");
		homepage.clickOnRegistration();
		RegistrationPage re=new RegistrationPage(driver);
		logger.info("providing customer details");
		re.setfirstname(prop.getProperty("firstName"));
		re.setlastname(prop.getProperty("lastName"));
		re.emailfield(prop.getProperty("email"));
		re.setphonefield(prop.getProperty("phoneNumber"));
		re.setpassword(prop.getProperty("password"));
		re.confirmpassword(prop.getProperty("password"));
		re.clickonNewsletter();
		re.clickonprivacypolicy();
		re.clickoncontinuebutton();
		
		logger.info("completRegistration Excution finished");
	
}
}
