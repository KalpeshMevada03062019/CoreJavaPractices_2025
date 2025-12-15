package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	@Given("User is on login page")
	public void user_is_on_login_page() {
	System.out.println("User is on login page");
	}


	@When("User enters username and password")
	public void user_enter_username_and_password() {
	    System.out.println("User enters username and password");
	}


	@And("User clicks on login button")
	public void user_click_on_login_button() {
	    System.out.println("User clicks on login button");
	}


	@Then("User should be on landing page")
	public void user_should_be_on_landing_page() {
	System.out.println("User is on landing page");
	}
}
