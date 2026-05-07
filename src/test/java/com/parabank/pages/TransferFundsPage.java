package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class TransferFundsPage extends BasePage {
    private final By amountInput = By.id("amount");
    private final By fromAccountSelect = By.id("fromAccountId");
    private final By toAccountSelect = By.id("toAccountId");
    private final By transferButton = By.xpath("//input[translate(@value,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='TRANSFER']");
    private final By resultTitle = By.cssSelector("#rightPanel h1");
    private final By resultMessage = By.cssSelector("#rightPanel p");
    private final By rightPanel = By.id("rightPanel");

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    public TransferFundsPage transfer(String amount, String fromAccount, String toAccount) {
        type(amountInput, amount);
        selectByValue(fromAccountSelect, fromAccount);
        selectByValue(toAccountSelect, toAccount);
        click(transferButton);
        waitForPageText("Transfer Complete");
        return this;
    }

    public TransferFundsPage submitWithoutAmount() {
        click(transferButton);
        return this;
    }

    public TransferFundsPage submitWithInvalidAmount() {
        type(amountInput, "invalid");
        click(transferButton);
        waitForPageText("Error");
        return this;
    }

    public String selectedFromAccount() {
        return selectedValue(fromAccountSelect);
    }

    public String selectedToAccount() {
        if (optionCount(toAccountSelect) > 1) {
            selectByIndex(toAccountSelect, 1);
        }
        return selectedValue(toAccountSelect);
    }

    public TransferFundsPage chooseSecondDestinationAccount() {
        selectByIndex(fromAccountSelect, 0);
        if (optionCount(toAccountSelect) > 1) {
            selectByIndex(toAccountSelect, 1);
        }
        return this;
    }

    public String resultTitle() {
        return firstTextOrPageText(resultTitle);
    }

    public String resultMessage() {
        return firstTextOrPageText(resultMessage);
    }

    public String errorMessage() {
        return text(rightPanel);
    }

    private String firstTextOrPageText(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        if (!elements.isEmpty() && !elements.get(0).getText().trim().isEmpty()) {
            return elements.get(0).getText().trim();
        }
        return pageText();
    }
}
