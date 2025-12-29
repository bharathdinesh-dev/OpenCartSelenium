package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_sanity_001 extends BaseClass {

	@Test(dataProvider = "RegisterData",dataProviderClass = DataProviders.class,groups = "sanity")
	void accountReg(String firstName,String lastName,String email,String tele,String pwd,String cnfrmPwd,String sub) {
	System.out.println("*******************************sanity******************************************");
	HomePage hp=new HomePage(driver);
//	hp.clickLogin();
	hp.clickRegister();
	
	RegistrationPage rg=new RegistrationPage(driver);
	rg.enterFirstName(firstName);
	rg.enterLastName(lastName);
	rg.enterEmail(email);
	rg.enterTelephone(tele);
//	String pwd=randomCharacter(8);
	rg.enterpwd(pwd);
	rg.enterCnfrmPwd(pwd);
	rg.clickSubYes();
	rg.selectTerms();
	rg.clickConfirm();
	
	
	}
}
