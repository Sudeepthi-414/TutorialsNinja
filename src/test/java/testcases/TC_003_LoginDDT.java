package testcases;

import org.testng.annotations.Test;

import Pageobjects.Homepage;
import Pageobjects.Loginpage;
import utilities.DataProviders;

public class TC_003_LoginDDT extends Baseclass {
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
	public void verify_LoginDDT(String email, String password, String exp) {
		
		Homepage hp=new Homepage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		Loginpage lp=new Loginpage(driver);
		lp.email(email);
		lp.password(password);
		lp.clickLoginButton();
		
	}

}
