package org.orangehrm.base;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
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

    @BeforeSuite
    public void loadConfig() {
        // Load the configuration file
        log.info("setup() called");
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeMethod
    public void setup() {
        String browser = prop.getProperty("browser");
        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else {
            log.warn("Only chrome browser is available");
        }
        // Implicit Wait
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        driver.manage().window().maximize();

        // Navigatge to URL
        driver.get(prop.getProperty("URL"));
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        log.info("tearDown() called");
        Thread.sleep(2000);
        if(driver != null) {
            driver.quit();
        }
    }
}
