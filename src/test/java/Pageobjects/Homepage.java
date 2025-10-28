package Pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage extends Basepage {

    // Constructor
    public Homepage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By lnkMyAccount = By.xpath("//span[normalize-space()='My Account']");
    By lnkRegister = By.xpath("//a[normalize-space()='Register']");
    By linkLogin = By.linkText("Login");

    // Action Methods
    public void clickMyAccount() {
        driver.findElement(lnkMyAccount).click();
    }

    public void clickRegister() {
        driver.findElement(lnkRegister).click();
    }

    public void clickLogin() {
        driver.findElement(linkLogin).click();
   
}

}
