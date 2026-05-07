package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.HomePage;
import com.parabank.pages.RegisterPage;
import com.parabank.utils.CustomerData;
import com.parabank.utils.LoginDataProvider;
import com.parabank.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserAuthenticationTest extends BaseTest {
    @Test
    public void verifySuccessfulRegistrationWithValidUniqueUserDetails() {
        CustomerData customer = TestDataFactory.uniqueCustomer();

        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .register(customer);

        Assert.assertTrue(registerPage.successMessage().contains(customer.username()));
    }

    @Test
    public void verifySuccessfulLoginWithRegisteredCredentials() {
        CustomerData customer = TestDataFactory.uniqueCustomer();
        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .register(customer);
        registerPage.navigation().logout();

        AccountsOverviewPage accountsOverviewPage = homePage().login(customer.username(), customer.password());

        Assert.assertTrue(accountsOverviewPage.isLoaded());
        Assert.assertTrue(accountsOverviewPage.accountCount() >= 1);
    }

    @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
    public void verifyLoginFailureWithWrongPasswordAndValidateErrorMessage(String username, String password) {
        HomePage homePage = homePage().attemptLogin(username, password);

        Assert.assertFalse(homePage.errorMessage().isBlank());
    }

    @Test
    public void verifyLogoutRedirectsToHomePage() {
        CustomerData customer = TestDataFactory.uniqueCustomer();
        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .register(customer);

        HomePage homePage = registerPage.navigation().logout();

        Assert.assertTrue(homePage.isAtHomePage());
    }
}
