package com.parabank.listeners;

import com.parabank.utils.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int retryCount;

    @Override
    public boolean retry(ITestResult result) {
        int maxRetryCount = Integer.parseInt(ConfigReader.get("retryCount", "0"));
        if (retryCount < maxRetryCount) {
            retryCount++;
            return true;
        }
        return false;
    }
}
