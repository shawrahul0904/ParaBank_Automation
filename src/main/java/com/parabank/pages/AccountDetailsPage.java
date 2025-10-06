package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class AccountDetailsPage extends BasePage {

    @FindBy(xpath = "//h1[text()='Account Details']")
    private WebElement accountDetailsHeading;

    @FindBy(id = "accountId")
    private WebElement accountNumber;

    @FindBy(xpath = "//td[@id='accountType']")
    private WebElement accountType;

    @FindBy(xpath = "//td[@id='balance']")
    private WebElement balance;

    @FindBy(xpath = "//td[@id='availableBalance']")
    private WebElement availableBalance;

    @FindBy(xpath = "//table[@id='transactionTable']/tbody/tr")
    private List<WebElement> transactionRows;

    @FindBy(id = "month")
    private WebElement activityPeriodDropdown;

    @FindBy(id = "transactionType")
    private WebElement transactionTypeDropdown;

    @FindBy(css = "input[value='Go']")
    private WebElement goButton;

    @FindBy(xpath = "//table[@id='transactionTable']/tbody/tr[1]/td[3]")
    private WebElement firstTransactionAmount;

    @FindBy(xpath = "//table[@id='transactionTable']/tbody/tr[1]/td[2]")
    private WebElement firstTransactionType;



    private Log log = new Log(AccountDetailsPage.class);

    public AccountDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountDetailsDisplayed() {
        log.info("Checking if Account Details heading is displayed");
        return accountDetailsHeading.isDisplayed();
    }

    public String getAccountNumber() {
        waitForElementVisible(accountNumber);
        String accNum = accountNumber.getText().trim();
        log.info("Account Number displayed: " +  accNum);
        return accNum;
    }

    public String getAccountType() {
        waitForElementVisible(accountType);
        String type = accountType.getText().trim();
        log.info("Account Type displayed: " + type);
        return type;
    }

    public String getBalance() {
        waitForElementVisible(balance);
        String bal = balance.getText().trim();
        log.info("Balance displayed: " + bal);
        return bal;
    }

    public String getAvailableBalance() {
        waitForElementVisible(availableBalance);
        String available = availableBalance.getText();
        log.info("Available Balance displayed: " + available);
        return available;
    }

    public void selectActivityPeriod(String period) {
        log.info("Selecting activity period: " + period);
        selectByVisibleText(activityPeriodDropdown, period);
    }

    public void selectTransactionType(String type) {
        log.info("Selecting transaction type: " + type);
        selectByVisibleText(transactionTypeDropdown, type);
    }

    public void clickGo() {
        log.info("Clicking Go button to apply filters");
        click(goButton);
    }

    public int getFilteredTransactionCount() {
        int count = transactionRows.size();
        return count;
    }

    public int getTransactionCount() {
        int count = transactionRows.size();
        log.info("Number of transactions: " + count);
        return count;
    }

    public String getLatestTransactionAmount() {
        if (transactionRows.isEmpty()) {
            log.warn("No transactions available in table");
            return null;
        }
        WebElement lastRow = transactionRows.get(transactionRows.size() - 1);
        String amt = lastRow.findElement(By.xpath("./td[3]")).getText();
        log.info("Latest transaction amount: " + amt);
        return amt;
    }

    public String getLatestTransactionType() {
        if (transactionRows.isEmpty()) {
            log.warn("No transactions available in table");
            return null;
        }
        WebElement lastRow = transactionRows.get(transactionRows.size() - 1);
        WebElement typeLink = lastRow.findElement(By.xpath("./td[2]/a"));
        String type = typeLink.getText().trim();
        log.info("Latest transaction type: " + type);
        return type;
    }

}
