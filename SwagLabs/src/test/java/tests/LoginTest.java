package tests;
//hai
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest  {
	
	protected WebDriver driver;
	
	@BeforeMethod
	
	public void launchURL() {
		
		driver =new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
	}

	@Test
	
	public void verifyLoginwithBlankPassword() {
		LoginPage login = new LoginPage(driver);
		login.enterUserName("standard_user");
		login.ClickOnLogin();
		
	}
	
	@Test
	
	public void verifyLoginwithValidPassword() {
		LoginPage login = new LoginPage(driver);
		login.enterUserName("standard_user");
		login.enterPassword("secret_sauce");
		login.ClickOnLogin();
		
	}
	
	@Test
	
	public void verifyLoginwithBlankUsrname() {
		LoginPage login = new LoginPage(driver);
		//login.enterUserName("standard_user");
		login.enterPassword("secret_sauce");
		login.ClickOnLogin();
		
	}
	
}
