package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends Base{

	public MyAccountPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="")
	WebElement logout;
	public void logindropmenue() {
		logout.click();
	}
	

}
