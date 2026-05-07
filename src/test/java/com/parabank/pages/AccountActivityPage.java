package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.regex.Pattern;

public class AccountActivityPage extends BasePage {
    private static final Pattern ACCOUNT_NUMBER = Pattern.compile("Account Number:\\s*(\\d+)");
    private static final Pattern BALANCE = Pattern.compile("Balance:\\s*(\\$[0-9,.]+)");

    private final By rightPanel = By.id("rightPanel");
    private final By transactionRows = By.cssSelector("#transactionTable tbody tr");
    private final By transactionLinks = By.cssSelector("#transactionTable tbody tr td a");
    private final By transactionDates = By.cssSelector("#transactionTable tbody tr td:first-child");
    private final By accountsOverviewLink = By.linkText("Accounts Overview");

    public AccountActivityPage(WebDriver driver) {
        super(driver);
    }

    public String accountNumber() {
        return waitForTextMatch(rightPanel, ACCOUNT_NUMBER);
    }

    public String balance() {
        return waitForTextMatch(rightPanel, BALANCE);
    }

    public boolean hasTransactionRows() {
        return !visibleElements(transactionRows).isEmpty();
    }

    public String firstTransactionId() {
        return visibleElements(transactionLinks).get(0).getText().trim();
    }

    public String firstTransactionDate() {
        return visibleElements(transactionDates).get(0).getText().trim();
    }

    public TransactionDetailsPage openFirstTransaction() {
        visibleElements(transactionLinks).get(0).click();
        return new TransactionDetailsPage(driver);
    }

    public AccountsOverviewPage backToOverview() {
        click(accountsOverviewLink);
        return new AccountsOverviewPage(driver);
    }

}
