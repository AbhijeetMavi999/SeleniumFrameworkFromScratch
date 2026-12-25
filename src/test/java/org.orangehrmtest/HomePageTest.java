package org.orangehrmtest;

import org.orangehrm.base.BaseClass;
import org.orangehrm.pages.HomePage;
import org.orangehrm.pages.LoginPage;
import org.orangehrm.listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class HomePageTest extends BaseClass {

    private LoginPage loginPage;
    private HomePage homePage;

//    @BeforeMethod
//    public void initPageObjects() {
//        this.loginPage = new LoginPage(getDriver());
//        this.homePage = new HomePage(getDriver());
//    }

    @Test
    public void verifyOrangeHRMLogo() {
        loginPage.login("Admin", "admin123");
        Assert.assertTrue(homePage.isOrangeHRMLogoVisible(), "Logo is not visible");
    }
}
