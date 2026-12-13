package org.orangehrmtest;

import org.orangehrm.base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DummyTest2  extends BaseClass {

    @Test
    public void dummyTest2() {
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }
}
