package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransactionDetailsPage extends BasePage {
    private final By title = By.cssSelector("#rightPanel h1");
    private final By transactionId = By.cssSelector("#rightPanel table tr:nth-child(1) td:nth-child(2)");
    private final By amount = By.cssSelector("#rightPanel table tr:nth-child(5) td:nth-child(2)");

    public TransactionDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return text(title).contains("Transaction Details");
    }

    public String transactionId() {
        return text(transactionId);
    }

    public String amount() {
        return text(amount);
    }
}
