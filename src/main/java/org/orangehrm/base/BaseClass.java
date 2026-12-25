package org.orangehrm.base;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.orangehrm.actiondriver.ActionDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

@Slf4j
public class BaseClass {

    protected static Properties prop;
    protected static WebDriver driver;
    private static ActionDriver actionDriver;

    public static Properties getProp() {
        return prop;
    }
    public void setProp(Properties prop) {
        this.prop = prop;
    }

    public static WebDriver getDriver() {
        return driver;
    }
    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public static ActionDriver getActionDriver() {
        return actionDriver;
    }

    @BeforeSuite
    public void loadConfig() {
        log.info("Loading test configuration");
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            prop.load(fis);
            log.info("Test configuration loaded");
        } catch (Exception e) {
            log.error("Failed to load test configuration", e);
            throw new RuntimeException(e);
        }
    }

    @BeforeMethod
    public void setup() {
        String browser = prop.getProperty("browser");
        if(browser.equalsIgnoreCase("chrome")) {
            log.info("Starting Chrome WebDriver");
            driver = new ChromeDriver();
        } else {
            log.error("Unsupported browser configured: {}", browser);
            throw new IllegalArgumentException("Only chrome browser is available");
        }
        // Implicit Wait
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        driver.manage().window().maximize();

        // Navigate to URL
        log.info("Navigating to application URL");
        driver.get(prop.getProperty("URL"));

        // Initialize the actionDriver only once
        if (actionDriver == null) {
            actionDriver = new ActionDriver(driver);
            log.info("ActionDriver initialized");
        }
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        log.info("Closing WebDriver");
        Thread.sleep(2000);
        if(driver != null) {
            driver.quit();
            log.info("WebDriver closed");
        }
        driver = null;
        actionDriver = null;
    }
}
