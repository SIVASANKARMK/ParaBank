package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("input[value='Log In']");
    private final By registerLink = By.linkText("Register");
    private final By homePanel = By.id("leftPanel");
    private final By errorMessage = By.cssSelector("#rightPanel .error");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage openRegistrationPage() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    public AccountsOverviewPage login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        return new AccountsOverviewPage(driver);
    }

    public HomePage attemptLogin(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }

    public boolean isAtHomePage() {
        return isDisplayed(homePanel) && isDisplayed(loginButton);
    }

    public String errorMessage() {
        return text(errorMessage);
    }
}
