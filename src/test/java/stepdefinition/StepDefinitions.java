package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions {
	@Given("^Navigatre to url$")
	public void Navigatre_to_url(){
		 System.out.println("Opened login page");
		
	}
		@When("^Enter the password (.+)$")
	public void Enter_the_password(String password) {
		 System.out.println("Password entered");
	}
				
	@When("^click on next button$")
	public void click_on_next_button() {
		 System.out.println("Next button clicked");
	}
	@Then("User should land on home page")
	public void User_should_land_on_home_page(){
		 System.out.println("Home page");
	}
	@Then("User should land on home sub page")
	public void User_should_land_on_home_sub_page(){
		 System.out.println("Sub page");
	}
}
