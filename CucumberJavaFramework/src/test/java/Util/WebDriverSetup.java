package Util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class WebDriverSetup {
	
	public static WebDriver driver;
	public static Properties prop;
	
	@Before
	public void setUp() {
		
		try {
			prop= new Properties();
		
			FileInputStream fin = new FileInputStream("C:/Users/sneha/eclipse-workspace/CucumberJavaFramework/src/test/resources/Config/config.properties");
			
			prop.load(fin);
		}catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		String browser_name = prop.getProperty("browser");
		if(browser_name.equals("Chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:/All Softwares/chromedriver-win64/chromedriver-win64/chromedriver.exe");
			driver = new ChromeDriver();
		}
		else if(browser_name.equals("Firefox")) {
			System.setProperty("webdriver.firefox.driver", "C:/All Softwares/geckodriver-v0.36.0-win-aarch64/geckodriver.exe");
			driver = new FirefoxDriver();
		}
		else if(browser_name.equals("Edge")) {
			System.setProperty("webdriver.edge.driver", "C:/All Softwares/edgedriver_win64/msedgedriver.exe");
			driver = new InternetExplorerDriver();
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(TestUtil.PAGE_LOAD_TIMEOUT, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(TestUtil.IMPLICIT_WAIT, TimeUnit.SECONDS);
		
	}
	
	@After
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
}
