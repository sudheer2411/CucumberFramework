package com.stepdefination;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.LoginPage;
import POM.RegisterPage;
import io.cucumber.java.en.*;

public class StepDef2 {
	
	WebDriver driver;
	LoginPage lp;
	RegisterPage rp;
	
	@Given("User should open chrome browser")
	public void user_should_open_chrome_browser() {
		
		    System.setProperty("webdriver.chrome.driver","C:\\Users\\Sudhir\\Desktop\\geckodriver-v0.33.0-win32\\chromedriver_win32 (1)\\chromedriver.exe");
	    	
	        driver = new ChromeDriver();
	    	
	    	driver.manage().window().maximize();
	    	
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    
	}
	@Given("open the webpage with valid url")
	public void open_the_webpage_with_valid_url() throws Exception {
		
		driver.get("file:///C:/Users/Sudhir/Desktop/manual%20Tetsing/Automation_Testing/Selenium_Softwares_lyst1740984732800/Selenium%20Softwares/Offline%20Website/index.html");
		
		Thread.sleep(3000);
    	lp = new LoginPage(driver);
    	
	    
	}

	
	@Given("user should click on registerNewMembershipLink")
	public void user_should_click_on_register_new_membership_link() {
		rp= new RegisterPage(driver);
    	
    	lp.regMember();
	}

	@When("when user add valid name")
	public void when_user_add_valid_name() {
		
		rp.registername("sudhir");
	    
	}

	@When("when user add valid mobile")
	public void when_user_add_valid_mobile() {
	    
		rp.registerMobile("72634872634876");
	}

	@When("when user add valid Email")
	public void when_user_add_valid_email() {
	    
		rp.registerMail("abc@gmail.com");
	}

	@When("when user add valid Password")
	public void when_user_add_valid_password() {
	    
		rp.registerPass("123456");
	}

	@When("click on sign in button")
	public void click_on_sign_in_button() {
	    rp.registerClick();
	}

	@Then("user registred succesfull message should be visible.")
	public void user_registred_succesfull_message_should_be_visible() {
	    
		Alert alt=driver.switchTo().alert();
		String s1= alt.getText();
		alt.accept();
	    Assert.assertEquals(s1, "User registered successfully.");
		
	}
	

	@When("user input {string} and input {string}")
	public void user_input_and_input(String user, String pass) {
		
		lp.loginMail(user);
		lp.loginPass(pass);
	    
	}
	@When("click on login button")
	public void click_on_login_button() {
	    
		lp.loginClick();
	}
	@Then("verify the {string} after clicking on login")
	public void verify_the_after_clicking_on_login(String title) {
	    
		String Acttitle =driver.getTitle();
		if(Acttitle.contains(title))
			Assert.assertTrue(true);
		else
			Assert.assertTrue(false);
		
	}

	
	@Then("close the browser")
	public void close_the_browser() {
		
		driver.quit();
	    
	}



}
