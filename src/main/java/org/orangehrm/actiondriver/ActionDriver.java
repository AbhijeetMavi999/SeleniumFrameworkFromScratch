package org.orangehrm.actiondriver;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.orangehrm.base.BaseClass;

import java.time.Duration;

@Slf4j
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
            log.warn("Timed out waiting for element to be clickable: {}", by, e);
            throw new org.openqa.selenium.TimeoutException("Element not clickable: " + by, e);
        }
    }

    // Wait for the element to be visible
    public void waitForElementToBeVisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (org.openqa.selenium.TimeoutException e) {
            log.warn("Timed out waiting for element to be visible: {}", by, e);
            throw new org.openqa.selenium.TimeoutException("Element not visible: " + by, e);
        }
    }

    public void click(By by) {
        log.debug("Clicking element: {}", by);
        waitForElementToBeClickable(by);
        driver.findElement(by).click();
    }

    public void enterText(By by, String value) {
        log.debug("Entering text in element: {}", by);
        waitForElementToBeVisible(by);
        driver.findElement(by).clear();
        driver.findElement(by).sendKeys(value);
    }

    public String getText(By by) {
        log.debug("Reading text from element: {}", by);
        waitForElementToBeVisible(by);
        return driver.findElement(by).getText();
    }

    public boolean compareValues(By by, String expectedValue) {
        waitForElementToBeVisible(by);
        String actualValue = driver.findElement(by).getText();
        if (actualValue.equals(expectedValue)) {
            log.debug("Text matched for element: {}", by);
            return true;
        } else {
            log.warn("Text did not match for element: {}", by);
            return false;
        }
    }

    public boolean isDisplayed(By by) {
        log.debug("Checking visibility of element: {}", by);
        waitForElementToBeVisible(by);
        return driver.findElement(by).isDisplayed();
    }

    public void waitForPageLoad(int timeOutInSec) {
        try {
            wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(
                    (WebDriver -> ((JavascriptExecutor) WebDriver)
                            .executeScript("return document.readyState").equals("complete")));
            log.debug("Page loaded successfully");
        } catch (Exception e) {
            log.error("Timed out waiting for page load", e);
        }
    }

    public void scrollToElement(By by) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("argument[0], scrollIntoView(true)", element);
        } catch (Exception e) {
            log.error("Failed to scroll to element: {}", by, e);
        }
    }
}
