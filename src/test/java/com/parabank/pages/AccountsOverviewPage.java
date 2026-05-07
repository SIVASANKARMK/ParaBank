package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AccountsOverviewPage extends BasePage {
    private final By title = By.cssSelector("#rightPanel h1");
    private final By accountRows = By.cssSelector("#accountTable tbody tr");
    private final By accountLinks = By.cssSelector("#accountTable tbody tr td:first-child a");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    public NavigationMenu navigation() {
        return new NavigationMenu(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(title);
    }

    public int accountCount() {
        return visibleElements(accountLinks).size();
    }

    public List<String> accountNumbers() {
        List<String> numbers = new ArrayList<>();
        for (WebElement accountLink : populatedAccountLinks()) {
            numbers.add(accountLink.getText().trim());
        }
        return numbers;
    }

    public boolean eachAccountHasNumberAndBalance() {
        for (WebElement row : visibleElements(accountRows)) {
            if (row.findElements(By.tagName("a")).isEmpty()) {
                continue;
            }
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() < 3 || cells.get(0).getText().isBlank() || cells.get(1).getText().isBlank()) {
                return false;
            }
        }
        return true;
    }

    public AccountActivityPage openFirstAccountActivity() {
        populatedAccountLinks().get(0).click();
        return new AccountActivityPage(driver);
    }

    public String firstAccountNumber() {
        return accountNumbers().get(0);
    }

    public BigDecimal balanceForAccount(String accountNumber) {
        for (WebElement row : visibleElements(accountRows)) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (!cells.isEmpty() && cells.get(0).getText().trim().equals(accountNumber)) {
                return money(cells.get(1).getText());
            }
        }
        throw new IllegalArgumentException("Account not found in overview: " + accountNumber);
    }

    private BigDecimal money(String value) {
        return new BigDecimal(value.replace("$", "").replace(",", "").trim());
    }

    private List<WebElement> populatedAccountLinks() {
        return waitUntil(driver -> {
            List<WebElement> links = visibleElements(accountLinks).stream()
                    .filter(link -> !link.getText().trim().isEmpty())
                    .toList();
            return links.isEmpty() ? null : links;
        });
    }
}
