package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Util.WebDriverSetup;

public class SwagLabs_YourCartPage extends WebDriverSetup{

	//String checkout_btn= "//button[text()='Checkout']";
	//String continue_shopping_btn= "//button[@id='continue-shopping']";
	
	
	//Page Factory
	@FindBy(id="continue-shopping")
	WebElement continue_shopping_btn;
	
	@FindBy(id="checkout")
	WebElement checkout_btn;
	
	@FindBy(id="remove-sauce-labs-backpack")
	WebElement remove_backpack;
	
	public SwagLabs_YourCartPage() {
		PageFactory.initElements(driver, this);
	} 
	
	public String validateYourCartPageTitle() {
		String title = driver.getTitle();
		
		return title;
	}
	
	public void removeProductFromCart() {
		remove_backpack.click();
	}
	
	public SwagLabs_ProductsPage continueShopping() {
		continue_shopping_btn.click();
		
		return new SwagLabs_ProductsPage();
	}
	
	public SwagLabs_YourInformationPage checkout() {
		checkout_btn.click();
		
		return new SwagLabs_YourInformationPage();
	}
}
