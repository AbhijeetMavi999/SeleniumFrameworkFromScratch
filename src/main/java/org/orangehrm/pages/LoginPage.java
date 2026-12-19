package org.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.orangehrm.actiondriver.ActionDriver;

public class LoginPage {

    private ActionDriver actionDriver;

    public LoginPage(WebDriver driver) {
        this.actionDriver = new ActionDriver(driver);
    }

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");

    public void login(String username, String password) {
        actionDriver.enterText(usernameField, username);
        actionDriver.enterText(passwordField, password);
        actionDriver.click(loginButton);
    }

    public boolean isErrorMessageDisplayed() {
        return actionDriver.isDisplayed(errorMessage);
    }

    public String getErrorMessageText() {
        return actionDriver.getText(errorMessage);
    }

    public boolean verifyErrorMessage(String expectedErrorMessage) {
        return actionDriver.compareValues(errorMessage, expectedErrorMessage);
    }
}
