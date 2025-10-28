package testcases;

import org.testng.annotations.Test;

import Pageobjects.Homepage;
import Pageobjects.Loginpage;

public class TC_002Loginpage extends Baseclass {
	
	
	
	@Test
	  public void actualtest() throws InterruptedException {
		
		
		 /*Homepage hp = new Homepage(driver);
		  
		  hp.clickMyAccount();
		  hp.clickRegister();*/
		  
	     Loginpage lg= new Loginpage(driver);
	     lg.myaccount();
	     lg.login();
	     
	     
	     Thread.sleep(2000);
	     
	     lg.email("sudeepthi@gmail.com");
	     lg.password("deepthi124");
	     lg.loginbutton();
	     
	     
	     }
	
	

	     

}
