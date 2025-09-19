package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class RegistrationPage extends Base {

public RegistrationPage(WebDriver driver) {
		super(driver);
	}
@FindBy(xpath="//input[@id='input-firstname']")
WebElement firststnametext;
	public void setfirstname(String fname) {
		firststnametext.sendKeys(fname);
		
	}
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastnametext;
		public void setlastname(String lname) {
			lastnametext.sendKeys(lname);
			
		}
	
		@FindBy(xpath="//input[@id='input-email']")
		WebElement emailtext;
		public void emailfield(String email) {
			emailtext.sendKeys(email);
		}
		
		@FindBy(xpath="//input[@id='input-telephone']")
		WebElement phonetext;
	
   public void setphonefield(String phone) {
	   phonetext.sendKeys(phone);
   }
   
   @FindBy(xpath="//input[@id='input-password']")
   WebElement passwordfield;
   public void setpassword(String pwd) {
	   
	   passwordfield.sendKeys(pwd);
   }
   
  @FindBy(xpath="//input[@id='input-confirm']")
   WebElement cpassword;
   public void confirmpassword(String cpwd) {
	   cpassword.sendKeys(cpwd);
	   
   }
   
   @FindBy(xpath="//input[@value='0']")	
   WebElement newsletter;
   public void clickonNewsletter() {
	   newsletter.click();
	   
   }
   
   @FindBy(xpath="//input[@name='agree']")	
   WebElement privacypolicy;
   public void clickonprivacypolicy() {
	   privacypolicy.click();
	   
   }
   
   @FindBy(xpath="	//input[@value='Continue']")	
   WebElement continuebutton;
   public void clickoncontinuebutton() {
	   continuebutton.click();
	   
   }
}
