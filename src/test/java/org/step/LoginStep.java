package org.step;

import org.base.PageBase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep extends PageBase{
	
	@Given("To verify whether user navigate to login page")
	public void to_verify_whether_user_navigate_to_login_page() {
		String browserType = "edge";
		lauchBrowser(browserType);
		
		String url = getPropertyValue("url");
		driver.get(url);
	}
	@When("To verify whether user able to enter username")
	public void to_verify_whether_user_able_to_enter_username() {
	  
	    
	}
	@When("To verify whether user able to enter password")
	public void to_verify_whether_user_able_to_enter_password() {
	  
	    
	}
	@When("To verify whether user able to click on login button")
	public void to_verify_whether_user_able_to_click_on_login_button() {
	  
	    
	}
	@Then("To verify system displaying successful user loin page")
	public void to_verify_system_displaying_successful_user_loin_page() {
	  
	    
	}

}
