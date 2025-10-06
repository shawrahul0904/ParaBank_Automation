package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BillPayPage extends BasePage {

    @FindBy(xpath = "//h1[text()='Bill Payment Service']")
    private WebElement billPayHeading;

    @FindBy(name = "payee.name") private WebElement payeeName;
    @FindBy(name = "payee.address.street") private WebElement payeeAddress;
    @FindBy(name = "payee.address.city") private WebElement payeeCity;
    @FindBy(name = "payee.address.state") private WebElement payeeState;
    @FindBy(name = "payee.address.zipCode") private WebElement payeeZip;
    @FindBy(name = "payee.phoneNumber") private WebElement payeePhone;
    @FindBy(name = "payee.accountNumber") private WebElement payeeAccount;
    @FindBy(name = "verifyAccount") private WebElement verifyAccount;
    @FindBy(name = "amount") private WebElement amountField;
    @FindBy(name = "fromAccountId") private WebElement fromAccountDropdown;
    @FindBy(css = "input.button") private WebElement sendPaymentButton;
    @FindBy(xpath = "//h1[normalize-space()='Bill Payment Complete']")
    private WebElement confirmationMessage;

    @FindBy(xpath = "//span[@id='validationModel-amount-empty']")
    private WebElement errorMessage;

    @FindBy(xpath = "//a[normalize-space()='Accounts Overview']")
    private WebElement accountsOverview;


    private Log log = new Log(BillPayPage.class);

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    public boolean isBillPayPageDisplayed() {
        log.info("Checking if Bill Pay page heading is displayed");
        return billPayHeading.isDisplayed();
    }

    public void fillPayeeDetails(String name, String address, String city, String state,
                                 String zip, String phone, String accountNumber) {
        log.info("Filling Payee details");
        type(payeeName, name);
        type(payeeAddress, address);
        type(payeeCity, city);
        type(payeeState, state);
        type(payeeZip, zip);
        type(payeePhone, phone);
        type(payeeAccount, accountNumber);
        type(verifyAccount, accountNumber);
    }

    public void enterAmount(String amount) {
        log.info("Entering payment amount: " + amount);
        type(amountField, amount);
    }

    public void selectFromAccount(int index) {
        log.info("Selecting From Account: " + index);
        selectByIndex(fromAccountDropdown, index);
    }

    public void clickSendPayment() {
        log.info("Clicking Send Payment button");
        click(sendPaymentButton);
    }

    public String getConfirmationMessage() {
        waitForElementVisible(confirmationMessage);
        String msg = confirmationMessage.getText().trim();
        log.info("Captured bill payment confirmation: " + msg);
        return msg;
    }

    public String getErrorMessage() {
        String msg = errorMessage.getText();
        log.warn("Please enter valid details: " + msg);
        return msg;
    }

    public AccountsOverviewPage navigateToAccountsOverviewPage() {
        log.info("Navigating to Accounts Overview Page");
        click(accountsOverview);
        return new AccountsOverviewPage(driver);
    }
}
