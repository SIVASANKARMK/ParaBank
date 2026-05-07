package com.parabank.utils;

import org.testng.annotations.DataProvider;

public final class LoginDataProvider {
    private LoginDataProvider() {
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return new Object[][]{
                {TestDataReader.loginData("invalid.username"), TestDataReader.loginData("invalid.password")},
                {TestDataReader.loginData("empty.username"), TestDataReader.loginData("empty.password")}
        };
    }
}
