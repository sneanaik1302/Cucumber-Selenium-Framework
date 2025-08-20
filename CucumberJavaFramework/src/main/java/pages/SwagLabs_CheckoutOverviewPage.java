package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Util.WebDriverSetup;

public class SwagLabs_CheckoutOverviewPage extends WebDriverSetup{

	//Page Factory
	@FindBy(id="finish")
	WebElement finish_btn;
	
	@FindBy(id="cancel")
	WebElement cancel_btn;
	
	public SwagLabs_CheckoutOverviewPage() {
		PageFactory.initElements(driver, this);
	} 
	
	public String validateCheckoutOverviewPageTitle() {
		String title = driver.getTitle();
		
		return title;
	}
	
	public SwagLabs_CheckoutCompletePage overviewFinish() {
		finish_btn.click();
		
		return new SwagLabs_CheckoutCompletePage();
	}
	
	public SwagLabs_ProductsPage overviewCancel() {
		cancel_btn.click();
		
		return new SwagLabs_ProductsPage();
	}
}
