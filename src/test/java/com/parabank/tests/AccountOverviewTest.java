package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.AccountActivityPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.RegisterPage;
import com.parabank.utils.CustomerData;
import com.parabank.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountOverviewTest extends BaseTest {
    @Test
    public void verifyAccountsOverviewPageShowsAtLeastOneAccountAfterLogin() {
        AccountsOverviewPage accountsOverviewPage = registeredAccountsOverview();

        Assert.assertTrue(accountsOverviewPage.accountCount() >= 1);
    }

    @Test
    public void verifyEachAccountRowDisplaysAccountNumberAndBalance() {
        AccountsOverviewPage accountsOverviewPage = registeredAccountsOverview();

        Assert.assertTrue(accountsOverviewPage.eachAccountHasNumberAndBalance());
    }

    @Test
    public void openAccountActivityPageAndVerifyAccountNumberAndBalance() {
        AccountsOverviewPage accountsOverviewPage = registeredAccountsOverview();
        String expectedAccountNumber = accountsOverviewPage.firstAccountNumber();

        AccountActivityPage accountActivityPage = accountsOverviewPage.openFirstAccountActivity();

        Assert.assertEquals(accountActivityPage.accountNumber(), expectedAccountNumber);
        Assert.assertFalse(accountActivityPage.balance().isBlank());
    }

    @Test
    public void verifyNavigationBackFromAccountDetailReturnsToOverviewPage() {
        AccountsOverviewPage accountsOverviewPage = registeredAccountsOverview()
                .openFirstAccountActivity()
                .backToOverview();

        Assert.assertTrue(accountsOverviewPage.isLoaded());
    }

    private AccountsOverviewPage registeredAccountsOverview() {
        CustomerData customer = TestDataFactory.uniqueCustomer();
        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .register(customer);
        return registerPage.navigation().openAccountsOverview();
    }
}
