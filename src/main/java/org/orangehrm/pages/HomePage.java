package org.orangehrm.pages;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.orangehrm.actiondriver.ActionDriver;
import org.orangehrm.base.BaseClass;

@Slf4j
public class HomePage {

    public HomePage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    private ActionDriver actionDriver;
    private By adminTab = By.xpath("//span[text()='Admin']");
    private By orangeHRMLogo = By.xpath("//img[@alt='client brand banner']");

    public boolean isAdminTabVisible() {
        log.debug("Checking whether the Admin tab is visible");
        return actionDriver.isDisplayed(adminTab);
    }

    public boolean isOrangeHRMLogoVisible() {
        log.debug("Checking whether the OrangeHRM logo is visible");
        return actionDriver.isDisplayed(orangeHRMLogo);
    }
}
