package com.parabank.base;

import com.parabank.pages.HomePage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.createDriver();
        DriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected HomePage homePage() {
        return new HomePage(DriverFactory.getDriver());
    }
}
