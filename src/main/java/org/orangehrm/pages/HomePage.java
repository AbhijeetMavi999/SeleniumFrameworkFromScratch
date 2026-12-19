package org.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.orangehrm.actiondriver.ActionDriver;

public class HomePage {

    private ActionDriver actionDriver;
    private By adminTab = By.xpath("//span[text()='Admin']");
    private By orangeHRMLogo = By.xpath("//img[@alt='client brand banner']");

    public HomePage(WebDriver driver) {
        this.actionDriver = new ActionDriver(driver);
    }

    public boolean isAdminTabVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    public boolean isOrangeHRMLogoVisible() {
        return actionDriver.isDisplayed(orangeHRMLogo);
    }
}
