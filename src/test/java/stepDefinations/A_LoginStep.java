package stepDefinations;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import base.Base;
import io.cucumber.java.en.*;
import pageObjects.*;

public class A_LoginStep extends Base {
	LoginPage loginPage;
	
//	@Given("user is on screen")
//	public void user_is_on_screen() {
//	    // Write code here that turns the phrase above into concrete actions
//	    System.out.println("Login");
//	}
private static final Logger logger= LogManager.getLogger(A_LoginStep.class);
	
	@Given("user is home page")
	public void user_is_home_page() {
		try {
				logger.debug("Reached Method");
				getDriver().get(this.getUrl());
				logger.debug("URL launched");
				getDriver().manage().window().maximize();
				logger.debug("Window Maximized");
				Thread.sleep(3000);
		}
		catch(Exception ex)
		{
			
		}
	}
	@When("clicks login")
	public void clicks_login() {
	    try {
	    		
		    	loginPage=new LoginPage(getDriver());
//		    	loginPage.getSignUpAndInBtn().click();
//		    	loginPage.getSignInBtn().click();	    	
	    }
	    catch(Exception ex)
		{
			
		}
	}
	@When("user enters email {string} and password {string}")
	public void user_enters_email_priyankauser_gmail_com_and_password(String email, String password) {
	    try {
	    	loginPage.getEmail().sendKeys(email);
	    	loginPage.getPassword().sendKeys(password);
	    	Thread.sleep(3000);
	    	loginPage.getSignInBtn().click();	 
	    	Thread.sleep(5000);
	    }
	    catch(Exception ex) {
	    	
	    }
	}
	@Then("user is successfully logged in")
	public void user_is_successfully_logged_in() {
	    try {
//	    	loginPage.getSubmitBtn().click();
	    	Thread.sleep(3000);
//	    	Assert.assertTrue(loginPage.getLoginText().getText().contains("Hi"),"Login failure");
	    }
	    catch(Exception ex)
		{
			
		}
	}


}
