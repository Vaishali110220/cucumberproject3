package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    LoginPage login = new LoginPage(DriverFactory.getDriver());

    @Given("user is on login page")
    public void openLoginPage() {
        login.openUrl("https://example.com/login");
    }

    @When("user enters username {string} and password {string}")
    public void enterCredentials(String user, String pass) {
        login.enterUsername(user);
        login.enterPassword(pass);
    }

    @And("clicks login button")
    public void clickLogin() {
        login.clickLogin();
    }

    @Then("user should be logged in")
    public void validateLogin() {
        // Add assertion logic
        System.out.println("Login successful");
    }
}
