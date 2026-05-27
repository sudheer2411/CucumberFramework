package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	@FindBy(id="name") WebElement regname;
	@FindBy(id="mobile") WebElement regmob;
	@FindBy(id="email") WebElement regmail;
	@FindBy(id="password") WebElement regPass;
	@FindBy(xpath="//*[@id=\"form\"]/div[5]/div/button") WebElement signinclick;
	@FindBy(xpath="//a[text()='I already have a membership']") WebElement AlreadyUser;
	@FindBy(xpath="//div[@class='register-logo']//b") WebElement pageHeading;
	@FindBy(xpath="//div[@class='register-box-body']//p") WebElement regPageHeading;
	
	
	public RegisterPage(WebDriver driver) {

		PageFactory.initElements( driver,this);

	}


	public void registername(String name) {

		regname.sendKeys(name);

	}

	public void registerMobile(String mobile) {

		regmob.sendKeys(mobile);

	}

	public void registerMail(String email) {

		regmail.sendKeys(email);

	}

	public void registerPass(String pass) {

		regPass.sendKeys(pass);
	}
	
	public void registerClick() {

		signinclick.click();
	}
	
	public void AlreadyUser() {

		AlreadyUser.click();
	}
	
	public String textAlreadyUser() {

		return AlreadyUser.getText();
	}
	
	public String verifyPageHeading() {

		return pageHeading.getText();
	}
	
	public String verifyregPageHeading() {

		return regPageHeading.getText();
	}
	
	

}
