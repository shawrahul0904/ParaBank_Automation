package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TransferFundsPage extends BasePage {

    @FindBy(xpath = "//h1[normalize-space()='Transfer Funds']")
    private WebElement transferFundsHeading;

    @FindBy(xpath = "//input[@id='amount']")
    private WebElement amountField;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;

    @FindBy(css = "input.button")
    private WebElement transferButton;

    @FindBy(xpath = "//div[@id='showResult']//p[1]")
    private WebElement transferDetails;

    @FindBy(xpath = "//h1[normalize-space()='Transfer Complete!']")
    private WebElement confirmationMessage;

    @FindBy(xpath = "//a[normalize-space()='Accounts Overview']")
    private WebElement accountsOverview;

    private Log log = new Log(TransferFundsPage.class);

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isTransferFundsPageDisplayed() {
        log.info("Checking if Transfer Funds page is displayed");
        return transferFundsHeading.isDisplayed();
    }

    public void enterAmount(String amount) {
        log.info("Entering transfer amount: " + amount);
        type(amountField, amount);
    }

    public void selectFromAccount(int accountNumber) {
        log.info("Selecting From Account: " + accountNumber);
        waitForElementClickable(fromAccountDropdown);
        selectByIndex(fromAccountDropdown, accountNumber);
    }

    public void selectToAccount(int accountNumber) {
        log.info("Selecting To Account: " + accountNumber);
        waitForElementClickable(toAccountDropdown);
        selectByIndex(toAccountDropdown, accountNumber);
    }

    public void clickTransferButton() {
        log.info("Clicking Transfer button");
        click(transferButton);
    }

    public String getConfirmationMessage() {
        waitForElementVisible(confirmationMessage);
        waitForElementVisible(transferDetails);
        String detail = transferDetails.getText();
        String msg = confirmationMessage.getText().trim();
        log.info("Captured confirmation message: " + msg);
        log.info(detail);
        return msg;
    }

    public AccountsOverviewPage navigateToAccountsOverviewPage() {
        log.info("Navigating to Accounts Overview Page");
        click(accountsOverview);
        return new AccountsOverviewPage(driver);
    }
}
