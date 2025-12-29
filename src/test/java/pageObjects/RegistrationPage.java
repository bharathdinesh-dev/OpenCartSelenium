package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage extends BasePage {
//	Constructor
	public RegistrationPage(WebDriver driver){
		super(driver);
	}
	
//	Locator 
	@FindBy(id = "input-firstname")WebElement txt_firstname;
	@FindBy(id = "input-lastname")WebElement txt_lastname;
	@FindBy(id = "input-email")WebElement txt_email;
	@FindBy(id = "input-telephone")WebElement txt_telephone;
	@FindBy(id = "input-password")WebElement txt_pwd;
	@FindBy(id = "input-confirm")WebElement txt_cnfrm_pwd;
	@FindBy(xpath = "//label[text()='Yes']") WebElement radio_yes;
	@FindBy(xpath = "//label[text()='No']") WebElement radio_no;
	@FindBy(xpath = "//div[@class='pull-right']/input[@type='checkbox']") WebElement chk_terms;
	@FindBy(xpath = "//div[@class='pull-right']/input[@type='submit']")WebElement btn_confirm;
	
	
//	Actions 
	public void enterFirstName(String firstname) {
		txt_firstname.sendKeys(firstname);
	}
	public void enterLastName(String lastname) {
		txt_lastname.sendKeys(lastname);
	}
	public void enterEmail(String email) {
		txt_email.sendKeys(email);
	}
	public void enterTelephone(String Telephone) {
		txt_telephone.sendKeys(Telephone);
	}
	public void enterpwd(String pwd) {
		txt_pwd.sendKeys(pwd);
	}
	public void enterCnfrmPwd(String cnfrmPwd) {
		txt_pwd.sendKeys(cnfrmPwd);
	}
	public void clickSubYes() {
		radio_yes.click();
	}
	public void clickSubNo() {
		radio_no.click();
	}
	public void selectTerms() {
		chk_terms.click();
	}
	public void clickConfirm() {
		btn_confirm.click();
	}
	
}
