package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UpdateContactInfoPage extends BasePage {
    private final By firstNameInput = By.id("customer.firstName");
    private final By updateProfileButton = By.cssSelector("input[value='Update Profile']");
    private final By validationMessages = By.cssSelector("#rightPanel .error");

    public UpdateContactInfoPage(WebDriver driver) {
        super(driver);
    }

    public UpdateContactInfoPage clearMandatoryNameAndSubmit() {
        type(firstNameInput, "");
        click(updateProfileButton);
        return this;
    }

    public String firstNameValidationMessage() {
        return visibleElements(validationMessages).stream()
                .map(element -> element.getText().trim())
                .filter(message -> !message.isEmpty())
                .findFirst()
                .orElse("");
    }
}
