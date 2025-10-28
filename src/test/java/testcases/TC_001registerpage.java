package testcases;

import org.testng.annotations.Test;

import Pageobjects.Homepage;
import Pageobjects.RegisterPage;

public class TC_001registerpage extends Baseclass {
	
	
	
	
	
	  @Test
	  public void actualtest() throws InterruptedException {
		  
		 
	     RegisterPage rg = new RegisterPage(driver);
	     rg.clickMyAccount();
		  rg.clickRegister();
		  
		  
	     
	     rg.firstname(randomeString().toUpperCase());
	     rg.lastname(randomeString().toUpperCase());
	     rg.Email(randomeString()+"@gmail.com");
	     rg.Telephone(randomeNumber());
	     String password = randomAlphaNumeric();
	     rg.password(password);
	     rg.confirmpassword(password);
	     rg.Newsletter();
	     rg.checkbox();
	     rg.continuebutton();
	     Thread.sleep(5000);
	  }
	  
	  
	  
	   }


	

	



