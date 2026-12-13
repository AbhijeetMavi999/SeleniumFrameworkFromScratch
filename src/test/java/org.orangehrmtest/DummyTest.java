package org.orangehrmtest;

import org.orangehrm.base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DummyTest extends BaseClass {

    @Test
    public void dummyTest() {
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }
}
