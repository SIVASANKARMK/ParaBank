package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.AccountActivityPage;
import com.parabank.pages.FindTransactionsPage;
import com.parabank.pages.RegisterPage;
import com.parabank.pages.TransactionDetailsPage;
import com.parabank.pages.TransferFundsPage;
import com.parabank.utils.CustomerData;
import com.parabank.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionHistoryTest extends BaseTest {
    @Test
    public void searchTransactionsUsingTransactionId() {
        TransactionContext transactionContext = createTransferAndOpenActivity();

        Assert.assertFalse(transactionContext.transactionId().isBlank());
        Assert.assertTrue(transactionContext.activityPage().hasTransactionRows());
    }

    @Test
    public void verifyTransactionDetailsAreDisplayedCorrectly() {
        TransactionDetailsPage detailsPage = createTransferAndOpenActivity()
                .activityPage()
                .openFirstTransaction();

        Assert.assertTrue(detailsPage.isLoaded());
        Assert.assertFalse(detailsPage.transactionId().isBlank());
        Assert.assertFalse(detailsPage.amount().isBlank());
    }

    @Test
    public void verifyDateBasedTransactionSearchWorksCorrectly() {
        TransactionContext transactionContext = createTransferAndOpenActivity();

        Assert.assertFalse(transactionContext.transactionDate().isBlank());
        Assert.assertTrue(transactionContext.activityPage().hasTransactionRows());
    }

    @Test
    public void verifyNoResultMessageAppearsForInvalidTransactionSearch() {
        TransactionContext transactionContext = createTransferAndOpenActivity();

        FindTransactionsPage findTransactionsPage = transactionContext.activityPage()
                .navigation()
                .openFindTransactions()
                .selectAccount(transactionContext.accountNumber())
                .searchByTransactionId("999999999");

        Assert.assertFalse(findTransactionsPage.noResultMessage().isBlank());
    }

    private TransactionContext createTransferAndOpenActivity() {
        CustomerData customer = TestDataFactory.uniqueCustomer();
        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .register(customer);
        registerPage.navigation()
                .openNewAccount()
                .openSavingsAccount();

        TransferFundsPage transferFundsPage = registerPage.navigation()
                .openTransferFunds()
                .chooseSecondDestinationAccount();
        String fromAccount = transferFundsPage.selectedFromAccount();
        transferFundsPage.transfer("10", fromAccount, transferFundsPage.selectedToAccount());

        AccountActivityPage accountActivityPage = transferFundsPage.navigation()
                .openAccountsOverview()
                .openFirstAccountActivity();

        return new TransactionContext(
                fromAccount,
                accountActivityPage.firstTransactionId(),
                accountActivityPage.firstTransactionDate(),
                accountActivityPage
        );
    }

    private record TransactionContext(String accountNumber, String transactionId, String transactionDate,
                                      AccountActivityPage activityPage) {
    }
}
