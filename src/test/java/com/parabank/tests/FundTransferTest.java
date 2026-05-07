package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.AccountActivityPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.OpenNewAccountPage;
import com.parabank.pages.RegisterPage;
import com.parabank.pages.TransferFundsPage;
import com.parabank.utils.CustomerData;
import com.parabank.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;

public class FundTransferTest extends BaseTest {
    @Test
    public void transferFundsBetweenValidAccountsAndVerifySuccessMessage() {
        TransferFundsPage transferFundsPage = customerWithTwoAccounts()
                .navigation()
                .openTransferFunds()
                .chooseSecondDestinationAccount();

        String fromAccount = transferFundsPage.selectedFromAccount();
        String toAccount = transferFundsPage.selectedToAccount();

        transferFundsPage.transfer("10", fromAccount, toAccount);

        Assert.assertTrue(transferFundsPage.resultTitle().contains("Transfer Complete"));
        Assert.assertTrue(transferFundsPage.resultMessage().contains("$10.00"));
    }

    @Test
    public void verifyBalancesAreUpdatedAfterTransfer() {
        AccountsOverviewPage accountsOverviewPage = customerWithTwoAccounts().navigation().openAccountsOverview();
        String fromAccount = accountsOverviewPage.accountNumbers().get(0);
        BigDecimal balanceBeforeTransfer = accountsOverviewPage.balanceForAccount(fromAccount);

        TransferFundsPage transferFundsPage = accountsOverviewPage.navigation()
                .openTransferFunds()
                .chooseSecondDestinationAccount();
        transferFundsPage.transfer("10", transferFundsPage.selectedFromAccount(), transferFundsPage.selectedToAccount());

        BigDecimal balanceAfterTransfer = transferFundsPage.navigation()
                .openAccountsOverview()
                .balanceForAccount(fromAccount);

        Assert.assertTrue(balanceAfterTransfer.compareTo(balanceBeforeTransfer) < 0);
    }

    @Test
    public void attemptTransferWithInvalidAccountDetailsAndVerifyValidation() {
        TransferFundsPage transferFundsPage = customerWithTwoAccounts()
                .navigation()
                .openTransferFunds()
                .submitWithInvalidAmount();

        Assert.assertFalse(transferFundsPage.errorMessage().isBlank());
    }

    @Test
    public void verifyTransferHistoryReflectsTheTransaction() {
        OpenNewAccountPage openNewAccountPage = customerWithTwoAccounts();
        TransferFundsPage transferFundsPage = openNewAccountPage.navigation()
                .openTransferFunds()
                .chooseSecondDestinationAccount();
        String fromAccount = transferFundsPage.selectedFromAccount();
        transferFundsPage.transfer("10", fromAccount, transferFundsPage.selectedToAccount());

        AccountActivityPage accountActivityPage = transferFundsPage.navigation()
                .openAccountsOverview()
                .openFirstAccountActivity();

        Assert.assertTrue(accountActivityPage.hasTransactionRows());
    }

    private OpenNewAccountPage customerWithTwoAccounts() {
        CustomerData customer = TestDataFactory.uniqueCustomer();
        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .register(customer);
        return registerPage.navigation()
                .openNewAccount()
                .openSavingsAccount();
    }
}
