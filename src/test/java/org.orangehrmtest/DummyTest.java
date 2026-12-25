package org.orangehrmtest;

import org.orangehrm.base.BaseClass;
import org.orangehrm.listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class DummyTest extends BaseClass {

    @Test
    public void dummyTest() {
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }
}
