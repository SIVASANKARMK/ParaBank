package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationMenu extends BasePage {
    private final By accountsOverviewLink = By.linkText("Accounts Overview");
    private final By openNewAccountLink = By.linkText("Open New Account");
    private final By transferFundsLink = By.linkText("Transfer Funds");
    private final By billPayLink = By.linkText("Bill Pay");
    private final By findTransactionsLink = By.linkText("Find Transactions");
    private final By updateContactInfoLink = By.linkText("Update Contact Info");
    private final By logoutLink = By.linkText("Log Out");

    public NavigationMenu(WebDriver driver) {
        super(driver);
    }

    public AccountsOverviewPage openAccountsOverview() {
        click(accountsOverviewLink);
        return new AccountsOverviewPage(driver);
    }

    public OpenNewAccountPage openNewAccount() {
        click(openNewAccountLink);
        return new OpenNewAccountPage(driver);
    }

    public TransferFundsPage openTransferFunds() {
        click(transferFundsLink);
        return new TransferFundsPage(driver);
    }

    public BillPayPage openBillPay() {
        click(billPayLink);
        return new BillPayPage(driver);
    }

    public FindTransactionsPage openFindTransactions() {
        click(findTransactionsLink);
        return new FindTransactionsPage(driver);
    }

    public UpdateContactInfoPage openUpdateContactInfo() {
        click(updateContactInfoLink);
        return new UpdateContactInfoPage(driver);
    }

    public HomePage logout() {
        click(logoutLink);
        return new HomePage(driver);
    }
}
