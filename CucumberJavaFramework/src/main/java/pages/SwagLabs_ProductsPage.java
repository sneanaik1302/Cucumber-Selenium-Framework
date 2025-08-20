package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Util.WebDriverSetup;

public class SwagLabs_ProductsPage extends WebDriverSetup{

	//String backpack_add_to_cart= "//button[@id='add-to-cart-sauce-labs-backpack']";
	//String cart_link= "//a[@class='shopping_cart_link']";
	
	
	//Page Factory
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement backpack_add_to_cart;
	
	@FindBy(xpath = "//a[@class='shopping_cart_link']")
	WebElement cart_link;
	
	public SwagLabs_ProductsPage() {
		PageFactory.initElements(driver, this);
	} 
	
	public String validateProductsPageTitle() {
		String title = driver.getTitle();
		
		return title;
	}
	
	public void addProductToCart() {
		backpack_add_to_cart.click();
	}
	
	public SwagLabs_YourCartPage goToCart() {
		cart_link.click();
		
		return new SwagLabs_YourCartPage();
	}
}
