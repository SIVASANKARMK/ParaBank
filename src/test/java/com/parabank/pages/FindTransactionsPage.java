git initpackage com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FindTransactionsPage extends BasePage {
    private final By accountSelect = By.id("accountId");
    private final By transactionIdInput = By.xpath("//div[@id='rightPanel']//*[contains(normalize-space(),'Find by Transaction ID')]/following::input[1]");
    private final By findByIdButton = By.xpath("//div[@id='rightPanel']//*[contains(normalize-space(),'Find by Transaction ID')]/following::button[1] | //div[@id='rightPanel']//*[contains(normalize-space(),'Find by Transaction ID')]/following::input[@type='submit'][1]");
    private final By dateInput = By.xpath("//div[@id='rightPanel']//*[contains(normalize-space(),'Find by Date:')]/following::input[1]");
    private final By findByDateButton = By.xpath("//div[@id='rightPanel']//*[contains(normalize-space(),'Find by Date:')]/following::button[1] | //div[@id='rightPanel']//*[contains(normalize-space(),'Find by Date:')]/following::input[@type='submit'][1]");
    private final By transactionRows = By.cssSelector("#transactionTable tbody tr");
    private final By noResultMessage = By.cssSelector("#rightPanel p");
    private final By resultsTitle = By.cssSelector("#rightPanel h1");

    public FindTransactionsPage(WebDriver driver) {
        super(driver);
    }

    public FindTransactionsPage searchByTransactionId(String transactionId) {
        type(transactionIdInput, transactionId);
        click(findByIdButton);
        return this;
    }

    public FindTransactionsPage searchByToday() {
        return searchByDate(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("MM-dd-yyyy")));
    }

    public FindTransactionsPage searchByDate(String date) {
        type(dateInput, date);
        click(findByDateButton);
        return this;
    }

    public FindTransactionsPage selectAccount(String accountNumber) {
        selectByValue(accountSelect, accountNumber);
        return this;
    }

    public int transactionResultCount() {
        return visibleElements(transactionRows).size();
    }

    public String noResultMessage() {
        return text(noResultMessage);
    }
}
