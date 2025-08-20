package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Util.WebDriverSetup;

public class SwagLabs_CheckoutCompletePage extends WebDriverSetup{

	//Page Factory
	@FindBy(id="back-to-products")
	WebElement back_home_btn;
	
	
	public SwagLabs_CheckoutCompletePage() {
		PageFactory.initElements(driver, this);
	} 
	
	public String validateCheckoutCompletePageTitle() {
		String title = driver.getTitle();
		
		return title;
	}
	
	public SwagLabs_ProductsPage backToProducts() {
		back_home_btn.click();
		
		return new SwagLabs_ProductsPage();
	}
}
