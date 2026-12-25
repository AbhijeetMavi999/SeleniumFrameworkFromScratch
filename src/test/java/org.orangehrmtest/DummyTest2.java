package org.orangehrmtest;

import org.orangehrm.base.BaseClass;
import org.orangehrm.listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class DummyTest2  extends BaseClass {

    @Test
    public void dummyTest2() {
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }
}
