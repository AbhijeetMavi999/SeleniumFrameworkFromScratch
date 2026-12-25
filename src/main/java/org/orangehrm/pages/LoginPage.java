package org.orangehrm.pages;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.orangehrm.actiondriver.ActionDriver;
import org.orangehrm.base.BaseClass;

@Slf4j
public class LoginPage {

    private ActionDriver actionDriver;

    public LoginPage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");

    public void login(String username, String password) {
        log.info("Submitting login form");
        actionDriver.enterText(usernameField, username);
        actionDriver.enterText(passwordField, password);
        actionDriver.click(loginButton);
    }

    public boolean isErrorMessageDisplayed() {
        log.debug("Checking whether the login error message is displayed");
        return actionDriver.isDisplayed(errorMessage);
    }

    public String getErrorMessageText() {
        log.debug("Reading the login error message");
        return actionDriver.getText(errorMessage);
    }

    public boolean verifyErrorMessage(String expectedErrorMessage) {
        log.info("Verifying the login error message");
        return actionDriver.compareValues(errorMessage, expectedErrorMessage);
    }
}
