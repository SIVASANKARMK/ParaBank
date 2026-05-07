package com.parabank.pages;

import com.parabank.utils.CustomerData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private final By firstNameInput = By.id("customer.firstName");
    private final By lastNameInput = By.id("customer.lastName");
    private final By addressInput = By.id("customer.address.street");
    private final By cityInput = By.id("customer.address.city");
    private final By stateInput = By.id("customer.address.state");
    private final By zipCodeInput = By.id("customer.address.zipCode");
    private final By phoneInput = By.id("customer.phoneNumber");
    private final By ssnInput = By.id("customer.ssn");
    private final By usernameInput = By.id("customer.username");
    private final By passwordInput = By.id("customer.password");
    private final By confirmPasswordInput = By.id("repeatedPassword");
    private final By registerButton = By.cssSelector("input[value='Register']");
    private final By successTitle = By.cssSelector("#rightPanel h1");
    private final By errorMessages = By.cssSelector("#customerForm .error");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage register(CustomerData customerData) {
        type(firstNameInput, customerData.firstName());
        type(lastNameInput, customerData.lastName());
        type(addressInput, customerData.address());
        type(cityInput, customerData.city());
        type(stateInput, customerData.state());
        type(zipCodeInput, customerData.zipCode());
        type(phoneInput, customerData.phone());
        type(ssnInput, customerData.ssn());
        type(usernameInput, customerData.username());
        type(passwordInput, customerData.password());
        type(confirmPasswordInput, customerData.password());
        click(registerButton);
        waitForPageText("Account Services");
        return this;
    }

    public RegisterPage submitEmptyRegistration() {
        click(registerButton);
        return this;
    }

    public String successMessage() {
        return text(successTitle);
    }

    public int validationMessageCount() {
        return visibleElements(errorMessages).size();
    }

    public NavigationMenu navigation() {
        return new NavigationMenu(driver);
    }
}
