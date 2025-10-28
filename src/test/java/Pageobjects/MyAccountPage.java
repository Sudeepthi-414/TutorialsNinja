package Pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage extends Basepage {

    // Constructor
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    // Locator
    By linkLogout = By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']");

    // Action Method
    public void clickLogout() {
        driver.findElement(linkLogout).click();
    }

}
