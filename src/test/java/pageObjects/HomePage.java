package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Base {

	public HomePage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//a[@title='My Account']")
	WebElement MyaccountDropMenue;

	@FindBy(xpath = "//a[normalize-space()='Register']")
	WebElement RegistrationDropMenue;

	@FindBy(xpath = "//a[normalize-space()='Login']")
	WebElement LoginDropmenue;

	public void clickinLogin() {
		LoginDropmenue.click();

	}

	public void clickinMyAccount() {
		MyaccountDropMenue.click();
	}

	public void clickOnRegistration() {
		RegistrationDropMenue.click();
	}

}
