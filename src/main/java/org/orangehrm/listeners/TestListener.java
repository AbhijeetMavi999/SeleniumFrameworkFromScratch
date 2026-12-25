package org.orangehrm.listeners;

import lombok.extern.slf4j.Slf4j;
import org.testng.ITestListener;
import org.testng.ITestResult;

@Slf4j
public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Throwable failure = result.getThrowable();
        if (failure == null) {
            log.error("Test failed: {}", getTestName(result));
        } else {
            log.error("Test failed: {} - {}", getTestName(result), failure.getMessage(), failure);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("Test skipped: {}", getTestName(result), result.getThrowable());
    }

    private String getTestName(ITestResult result) {
        return result.getTestClass().getName() + "." + result.getMethod().getMethodName();
    }
}
