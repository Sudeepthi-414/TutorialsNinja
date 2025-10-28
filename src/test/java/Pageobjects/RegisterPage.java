package Pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends Basepage{
	
	
	
	public RegisterPage(WebDriver driver){
	     super(driver);
	  }
	  //Locators
	   // Locators
    By lnkMyAccount = By.xpath("//span[normalize-space()='My Account']");
    By lnkRegister = By.xpath("//a[normalize-space()='Register']");
	    
	       By firstname=By.xpath("//input[@id='input-firstname']");
	       By lastname=By.xpath("//input[@id='input-lastname']");
	      By Email = By.xpath("//input[@id='input-email']");
	      By telephone=By.xpath("//input[@id='input-telephone']");
	      By password=By.xpath("//input[@id='input-password']");
	      By confirmpassword =By.xpath("//input[@id='input-confirm']");
	      By newsselectter=By.xpath("//label[normalize-space()='Yes']");
	      By checkbox = By.xpath("//input[@name='agree']");
	      By continuebutton=By.xpath("//input[@value='Continue']");
	         
	      public void clickMyAccount() {
	          driver.findElement(lnkMyAccount).click();
	      }

	      public void clickRegister() {
	          driver.findElement(lnkRegister).click();
	      }
	
	    public void firstname(String ln) {
	  driver.findElement(firstname).sendKeys(ln);
	    
	  }
	   public void lastname(String ln1) {
	  driver.findElement(lastname).sendKeys(ln1);
	  
	  
	}
	
	   public void Email(String em) {
	  driver.findElement(Email).sendKeys(em);
	  
	  
	}
	   public void Telephone(String tp) {
	  driver.findElement(telephone).sendKeys(tp);
	  
	}
	   public void password(String pa) {
	  driver.findElement(password).sendKeys(pa);
	  
	  
	}
	    public void confirmpassword(String cps) {
	  driver.findElement(confirmpassword).sendKeys(cps);;
	  
	  
	}
	     public void Newsletter() {
	  driver.findElement(newsselectter).click();
	  
	  
	}
	    public void checkbox() {
	  driver.findElement(checkbox).click();
	  
	  
	}
	public void continuebutton() {
	  driver.findElement(continuebutton).click();
	  
	  
	}
	
	}


	


