package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage extends BasePage {
    private final By payeeNameInput = By.name("payee.name");
    private final By addressInput = By.name("payee.address.street");
    private final By cityInput = By.name("payee.address.city");
    private final By stateInput = By.name("payee.address.state");
    private final By zipInput = By.name("payee.address.zipCode");
    private final By phoneInput = By.name("payee.phoneNumber");
    private final By accountInput = By.name("payee.accountNumber");
    private final By verifyAccountInput = By.name("verifyAccount");
    private final By amountInput = By.name("amount");
    private final By sendPaymentButton = By.xpath("//input[translate(@value,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEND PAYMENT']");
    private final By validationErrors = By.xpath("//div[@id='rightPanel']//*[contains(normalize-space(),'do not match') or contains(normalize-space(),'required')]");

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    public BillPayPage submitWithInvalidAccountNumbers() {
        type(payeeNameInput, "Electric Company");
        type(addressInput, "1 Main Street");
        type(cityInput, "Austin");
        type(stateInput, "TX");
        type(zipInput, "73301");
        type(phoneInput, "5125550100");
        type(accountInput, "12345");
        type(verifyAccountInput, "99999");
        type(amountInput, "25");
        jsClick(sendPaymentButton);
        return this;
    }

    public int validationMessageCount() {
        return visibleElements(validationErrors).size();
    }
}
