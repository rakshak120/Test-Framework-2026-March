package StepDefinitions;

import io.cucumber.java.en.*;

public class LoginSteps {

@Given("user is on login page")
public void openLoginPage() {
System.out.println("User opened login page");
}

@When("user enters username and password")
public void enterCredentials() {
System.out.println("Entered credentials");
}

@Then("user should be logged in")
public void loginSuccess() {
System.out.println("Login successful");
}

}