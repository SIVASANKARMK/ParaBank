package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenNewAccountPage extends BasePage {
    private final By accountTypeSelect = By.id("type");
    private final By fromAccountSelect = By.id("fromAccountId");
    private final By openAccountButton = By.cssSelector("input[value='Open New Account']");
    private final By newAccountId = By.id("newAccountId");

    public OpenNewAccountPage(WebDriver driver) {
        super(driver);
    }

    public OpenNewAccountPage openSavingsAccount() {
        for (int i = 0; i < 3; i++) {
            try {
                selectByValue(accountTypeSelect, "1");
                selectByIndex(fromAccountSelect, 0);
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
                click(openAccountButton);
                visible(newAccountId);
                return this;
            } catch (Exception e) {
                if (i == 2) throw e;
                driver.navigate().refresh();
                try { Thread.sleep(2000); } catch (InterruptedException ie) {}
            }
        }
        return this;
    }

    public String newAccountNumber() {
        return text(newAccountId);
    }
}
