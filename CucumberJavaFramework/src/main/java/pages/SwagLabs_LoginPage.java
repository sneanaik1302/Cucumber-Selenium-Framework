package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Util.WebDriverSetup;

public class SwagLabs_LoginPage {

	WebDriver driver;
	
	//Page Factory
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement loginBtn;
	
	public SwagLabs_LoginPage() {
		PageFactory.initElements(driver, this);
	} 
	
	public String validateLoginPageTitle() {
		String title = driver.getTitle();
		
		return title;
	}
	
	public void validateLoginSwagLabs() {
		
		username.sendKeys(prop.getProperty("username"));
		password.sendKeys(prop.getProperty("password"));
	}
	
	public SwagLabs_ProductsPage validateClickSwagLabs() {

		String master = driver.getWindowHandle();
		loginBtn.click();
		
		for (String activeHandle : driver.getWindowHandles()) {
            if (!activeHandle.equals(master)) {
                driver.switchTo().window(activeHandle);
            }
		}
		return new SwagLabs_ProductsPage();
	}
	
}
