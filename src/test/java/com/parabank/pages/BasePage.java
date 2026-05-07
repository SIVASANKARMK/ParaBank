package com.parabank.pages;

import com.parabank.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class BasePage {
    protected final WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("timeout")));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> visibleElements(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElements(locator);
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void submit(By locator) {
        visible(locator).submit();
    }

    protected void jsClick(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", visible(locator));
    }

    protected void type(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(value);
        if (!value.equals(element.getAttribute("value"))) {
            element.clear();
            element.sendKeys(value);
        }
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    protected String value(By locator) {
        return visible(locator).getAttribute("value");
    }

    protected String pageText() {
        return visible(By.tagName("body")).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    protected void selectByValue(By locator, String value) {
        waitForSelectOptionsAtLeast(locator, 1);
        new Select(visible(locator)).selectByValue(value);
    }

    protected void selectByIndex(By locator, int index) {
        waitForSelectOptionsAtLeast(locator, index + 1);
        new Select(visible(locator)).selectByIndex(index);
    }

    protected String selectedValue(By locator) {
        waitForSelectOptionsAtLeast(locator, 1);
        Select select = new Select(visible(locator));
        try {
            return select.getFirstSelectedOption().getAttribute("value");
        } catch (Exception exception) {
            select.selectByIndex(0);
            return select.getFirstSelectedOption().getAttribute("value");
        }
    }

    protected int optionCount(By locator) {
        waitForSelectOptionsAtLeast(locator, 1);
        return new Select(visible(locator)).getOptions().size();
    }

    protected void waitForSelectOptionsAtLeast(By locator, int minimumCount) {
        wait.until(driver -> new Select(visible(locator)).getOptions().size() >= minimumCount);
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    protected void waitForText(By locator, String expectedText) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expectedText));
    }

    protected void waitForPageText(String expectedText) {
        wait.until(driver -> driver.findElement(By.tagName("body")).getText().contains(expectedText));
    }

    protected String waitForTextMatch(By locator, Pattern pattern) {
        return wait.until(driver -> {
            Matcher matcher = pattern.matcher(visible(locator).getText());
            return matcher.find() ? matcher.group(1).trim() : null;
        });
    }

    protected <T> T waitUntil(Function<WebDriver, T> condition) {
        return wait.until(condition);
    }

    public NavigationMenu navigation() {
        return new NavigationMenu(driver);
    }
}
