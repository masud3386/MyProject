package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogInPage extends Base {

	public LogInPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement emailforlogin;

	public void login_email(String sel) {
		emailforlogin.sendKeys(sel);
	}

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement loginpassword;

	public void login_password(String pfl) {
		loginpassword.sendKeys(pfl);
	}

	@FindBy(xpath = "//input[@value='Login']")
	WebElement loginclick;

	public void click_for_login() {
		loginclick.click();
	}

}
