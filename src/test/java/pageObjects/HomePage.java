package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class HomePage extends BasePage {
	
//	Constructor
	public HomePage(WebDriver driver){
		super(driver);
	}
	
//	locators
	@FindBy(xpath = "//span[text()='My Account']") WebElement btn_myacc;
	@FindBy(xpath = "//a[text()='Register']") WebElement btn_register;
	@FindBy(xpath = "//a[text()='Login']") WebElement btn_login;
	
//	Actions
	public void clickMyAcc() {
		btn_myacc.click();
	}

	public void clickLogin() {
		clickMyAcc();
		btn_login.click();
	}
	
	public void clickRegister() {
		clickMyAcc();
		btn_register.click();
	}
}
