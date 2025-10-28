package Pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage extends Basepage {
		  
		  public Loginpage(WebDriver driver){
		    super(driver);
		    
		  }
		  //Locators
		   By user=By.xpath("//input[@id='input-email']");
		   By pass=By.xpath("//input[@id='input-password']");
		   By loginbutton=By.xpath("//input[@value='Login']");
		   
		   
		   
		   
		   public  void email(String us) {
		    driver.findElement(user).sendKeys(us);
		  }
		  public void password(String pa) {
		    driver.findElement(pass).sendKeys(pa);
		  }
		  public void clickLoginButton() {
			    driver.findElement(loginbutton).click();
			}

		  
		  

		}


