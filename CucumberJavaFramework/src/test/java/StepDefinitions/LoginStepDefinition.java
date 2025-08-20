package StepDefinitions;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

import Util.WebDriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.*;
import static Util.WebDriverSetup.driver;

public class LoginStepDefinition{

	SwagLabs_LoginPage loginPage;
	SwagLabs_ProductsPage productPage;
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
	    System.out.println("user is on login page");
		driver.get(prop.getProperty("url"));
	    String title = driver.getTitle();
	    System.out.println("url launched...");
	}

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
		System.out.println("user enters valid username and password");
		username.sendKeys(prop.getProperty("username"));
		password.sendKeys(prop.getProperty("password"));
	}

	@And("user clicks on Submit button")
	public void user_clicks_on_submit_button() {
		System.out.println("user clicks on Submit button");
	    loginPage.validateClickSwagLabs();
	}

	@Then("user is logged in successfully")
	public void user_is_logged_in_successfully() {
		System.out.println("user is logged in successfully");
	    productPage.validateProductsPageTitle();
	}
	
	@When("user enters invalid username and password")
	public void user_enters_invalid_username_and_password() {
		System.out.println("user enters invalid username and password");
	    
	}

	@Then("user is not logged in successfully")
	public void user_is_not_logged_in_successfully() {
		System.out.println("user is not logged in successfully");
	    
	}
}
