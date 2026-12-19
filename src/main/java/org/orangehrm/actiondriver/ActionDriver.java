package org.orangehrm.actiondriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.orangehrm.base.BaseClass;

import java.time.Duration;

public class ActionDriver {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
    }

    // Wait for the element to be clickable
    public void waitForElementToBeClickable(By by) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new org.openqa.selenium.TimeoutException("Element not clickable: " + by, e);
        }
    }

    // Wait for the element to be visible
    public void waitForElementToBeVisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new org.openqa.selenium.TimeoutException("Element not visible: " + by, e);
        }
    }

    public void click(By by) {
        waitForElementToBeClickable(by);
        driver.findElement(by).click();
    }

    public void enterText(By by, String value) {
        waitForElementToBeVisible(by);
        driver.findElement(by).clear();
        driver.findElement(by).sendKeys(value);
    }

    public String getText(By by) {
        waitForElementToBeVisible(by);
        return driver.findElement(by).getText();
    }

    public boolean compareValues(By by, String expectedValue) {
        waitForElementToBeVisible(by);
        String actualValue = driver.findElement(by).getText();
        if (actualValue.equals(expectedValue)) {
            System.out.println("Values are matching");
            return true;
        } else {
            System.out.println("Values are not matching");
            return false;
        }
    }

    public boolean isDisplayed(By by) {
        waitForElementToBeVisible(by);
        return driver.findElement(by).isDisplayed();
    }

    public void waitForPageLoad(int timeOutInSec) {
        try {
            wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(
                    (WebDriver -> ((JavascriptExecutor) WebDriver)
                            .executeScript("return document.readyState").equals("complete")));
            System.out.println("Page loaded successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void scrollToElement(By by) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("argument[0], scrollIntoView(true)", element);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
