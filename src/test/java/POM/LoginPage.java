package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(id="email") WebElement emailCred;
	@FindBy(id="password") WebElement passcred;
	@FindBy(xpath="//button[text()='Sign In']") WebElement loginbutton;
	@FindBy(xpath="//a[text()='Register a new membership']") WebElement regMember;
	@FindBy(xpath="//div[@class=\"login-logo\"]//b") WebElement mainHeading;
	@FindBy(xpath="//div[@class=\"login-logo\"]//h4") WebElement subHeading;
	@FindBy(xpath="//p[@class=\"login-box-msg\"]") WebElement LoginHeading;
	@FindBy(xpath="//img") WebElement Logo;


	public LoginPage(WebDriver driver) {

		PageFactory.initElements( driver,this);

	}

	public void loginMail(String email) {

		emailCred.sendKeys(email);

	}

	public void loginPass(String pass) {

		passcred.sendKeys(pass);

	}

	public void loginClick() {

		loginbutton.click();

	}
	
	public void regMember() {

		regMember.click();

	}
	

	public String verifyHeading() {

		return mainHeading.getText();

	}
	
	public String verifysubHeading() {

		return subHeading.getText();

	}
	
	public String verifyLoginHeading() {

		return LoginHeading.getText();

	}
	
	public boolean VerifyLogo() {

		return Logo.isDisplayed();

	}
	

}
