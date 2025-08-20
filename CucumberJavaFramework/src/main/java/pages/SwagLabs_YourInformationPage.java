package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Util.WebDriverSetup;

public class SwagLabs_YourInformationPage extends WebDriverSetup{

	//String first_name= "//input[@type='text' and @id='first-name']";
	//String last_name= "//input[@type='text' and @id='last-name']";
	//String postal_code= "//input[@type='text' and @id='postal-code']";
	//String continue_btn= "//input[@type='submit' and @id='continue']";
	//String cancel_btn= "//button[@id='cancel']";
	
	
	//Page factory
	@FindBy(id="first-name")
	WebElement first_name;
	
	@FindBy(id="last-name")
	WebElement last_name;
	
	@FindBy(id="postal-code")
	WebElement postal_code;
	
	@FindBy(id="continue")
	WebElement continue_btn;
	
	@FindBy(id="cancel")
	WebElement cancel_btn;
	
	public SwagLabs_YourInformationPage() {
		PageFactory.initElements(driver, this);
	} 
	
	public String validateYourInformationPageTitle() {
		String title = driver.getTitle();
		
		return title;
	}
	
	public SwagLabs_CheckoutOverviewPage continueInfoDetails(String f_name, String l_name, String zip_code) {
		first_name.sendKeys(f_name);
		last_name.sendKeys(l_name);
		postal_code.sendKeys(zip_code);
		continue_btn.click();
		
		return new SwagLabs_CheckoutOverviewPage();
	}
	
	public SwagLabs_YourCartPage cancelInfoDetails() {
		cancel_btn.click();
		
		return new SwagLabs_YourCartPage();
	}
}
