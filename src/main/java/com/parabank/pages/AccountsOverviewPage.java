package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AccountsOverviewPage extends BasePage {


    @FindBy(css = "h1.title")
    private WebElement pageTitle;

    @FindBy(id = "accountTable")
    private WebElement accountsTable;

    @FindBy(css = "#accountTable tbody tr")
    private List<WebElement> accountRows;

    @FindBy(css = ".accountType")
    private List<WebElement> accountTypes;

    @FindBy(css = ".balance")
    private List<WebElement> accountBalances;

    @FindBy(css = ".availableBalance")
    private List<WebElement> availableBalances;

    @FindBy(linkText = "Account Details")
    private List<WebElement> accountDetailsLinks;

    @FindBy(linkText = "View Account")
    private List<WebElement> viewAccountLinks;

    @FindBy(linkText = "Open New Account")
    private WebElement openNewAccountLink;

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;

    @FindBy(linkText = "Bill Pay")
    private WebElement billPayLink;

    @FindBy(linkText = "Find Transactions")
    private WebElement findTransactionsLink;

    @FindBy(linkText = "Update Contact Info")
    private WebElement updateContactInfoLink;

    @FindBy(linkText = "Request Loan")
    private WebElement requestLoanLink;

    @FindBy(linkText = "Log Out")
    private WebElement logoutLink;

    @FindBy(id = "month")
    private WebElement monthDropdown;

    @FindBy(id = "transactionType")
    private WebElement transactionTypeDropdown;

    @FindBy(css = "input.button")
    private WebElement goButton;

    @FindBy(css = ".error")
    private WebElement errorMessage;

    @FindBy(css = ".title + p")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//h1[text()='Accounts Overview']")
    private WebElement accountsOverviewHeading;

    @FindBy(xpath = "//table[@id='accountTable']/tbody/tr/td[2]")
    private List<WebElement> allBalanceCells;

    @FindBy(xpath = "//b[contains(text(),'Total')]/../following-sibling::td")
    private WebElement totalBalanceCell;


    @FindBy(xpath = "//table[@id='accountTable']/tbody/tr[1]/td[1]/a")
    private WebElement firstAccountLink;

    @FindBy(xpath = "//a[normalize-space()='Contact Us']")
    private WebElement contactUs;


    private Log log = new Log(AccountsOverviewPage.class);

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }


    public boolean isAccountsOverviewDisplayed() {
        waitForElementVisible(pageTitle);
        log.info("Checking if Accounts Overview Page is displayed");
        return pageTitle.isDisplayed() &&
                pageTitle.getText().contains("Accounts Overview");
    }

    public int getAccountCount() {
        waitForElementVisible(accountsTable);
        return accountRows.size();
    }

    public AccountDetailsPage clickFirstAccount() {
        log.info("Clicking first account link in Accounts Overview table");
        click(firstAccountLink);
        return new AccountDetailsPage(driver);
    }

    public String getAccountType(int index) {
        if (index >= 0 && index < accountTypes.size()) {
            return accountTypes.get(index).getText();
        }
        return null;
    }

    public String getAccountBalance(int index) {
        if (index >= 0 && index < accountBalances.size()) {
            return accountBalances.get(index).getText();
        }
        return null;
    }

    public String getAvailableBalance(int index) {
        if (index >= 0 && index < availableBalances.size()) {
            return availableBalances.get(index).getText();
        }
        return null;
    }

//    public AccountDetailsPage clickAccountDetails(int index) {
//        if (index >= 0 && index < accountDetailsLinks.size()) {
//            click(accountDetailsLinks.get(index));
//            return new AccountDetailsPage(driver);
//        }
//        return null;
//    }
//
//    public AccountDetailsPage clickViewAccount(int index) {
//        if (index >= 0 && index < viewAccountLinks.size()) {
//            click(viewAccountLinks.get(index));
//            return new AccountDetailsPage(driver);
//        }
//        return null;
//    }
//

//
//
//
//
//

    public LoginPage logout() {
        click(logoutLink);
        return new LoginPage(driver);
    }



    public void selectMonth(String month) {
        Select monthSelect = new Select(monthDropdown);
        monthSelect.selectByVisibleText(month);
    }

    public void selectTransactionType(String type) {
        Select typeSelect = new Select(transactionTypeDropdown);
        typeSelect.selectByVisibleText(type);
    }

    public void clickGoButton() {
        click(goButton);
    }

    public String getErrorMessage() {
        waitForElementVisible(errorMessage);
        return errorMessage.getText();
    }

    public String getWelcomeMessage() {
        waitForElementVisible(welcomeMessage);
        return welcomeMessage.getText();
    }

    public boolean isAccountTableDisplayed() {
        waitForElementVisible(accountsTable);
        return accountsTable.isDisplayed();
    }

    public double getTotalBalance() {
        waitForElementVisible(accountsTable);
        double total = 0.0;

        for (WebElement balanceElement : accountBalances) {
            String balanceText = balanceElement.getText();
            // Remove $ and commas, then parse to double
            double balance = Double.parseDouble(balanceText.replace("$", "").replace(",", ""));
            total += balance;
        }

        return total;
    }

    public boolean verifyAccountExists(String accountNumber) {
        waitForElementVisible(accountsTable);

        for (WebElement row : accountRows) {
            if (row.getText().contains(accountNumber)) {
                return true;
            }
        }

        return false;
    }

    public OpenNewAccountPage navigateToOpenNewAccount() {
        log.info("Navigating to Open New Account page");
        click(openNewAccountLink);
        return new OpenNewAccountPage(driver);
    }

    public double getSumOfAllAccountBalances() {
        double sum = 0.0;
        int lastIndex = allBalanceCells.size()-1;
        for (int i = 0; i < lastIndex; i++) {
            String balText = allBalanceCells.get(i).getText().replace("$", "").replace(",", "").trim();
            sum += Double.parseDouble(balText);
        }
        log.info("Calculated sum of all account balances (excluding total row): " + sum);
        return sum;
    }

    public double getDisplayedTotalBalance() {
        String totalText = totalBalanceCell.getText().replace("$", "").replace(",", "").trim();
        double total = Double.parseDouble(totalText);
        log.info("Displayed total balance: " + total);
        return total;
    }

    public TransferFundsPage navigateToTransferFunds() {
        log.info("Navigating to Transfer Funds page");
        click(transferFundsLink);
        return new TransferFundsPage(driver);
    }

    public AccountDetailsPage clickAccountByRow(int rowIndex) {
        log.info("Clicking account link at row index: " + rowIndex);

        WebElement accountLink = accountRows.get(rowIndex).findElement(By.xpath("./td[1]/a"));
        String accId = accountLink.getText();

        log.info("Navigating to Account Details of account: " + accId);
        accountLink.click();

        return new AccountDetailsPage(driver);
    }

    public BillPayPage navigateToBillPay() {
        log.info("Navigating to Bill Pay page");
        click(billPayLink);
        return new BillPayPage(driver);
    }

    public RequestLoanPage navigateToRequestLoan() {
        log.info("Clicking and Navigating to Request Loan Page");
        click(requestLoanLink);
        return new RequestLoanPage(driver);
    }

    public FindTransactionsPage navigateToFindTransactions() {
        log.info("Clicking on Find Transaction and Navigating to Find Transaction Page");
        click(findTransactionsLink);
        return new FindTransactionsPage(driver);
    }

    public ContactPage navigateToContact() {
        click(contactUs);
        log.info("Clicked On ContactUs Link and Navigating to Contact Us page");
        return new ContactPage(driver);
    }

    public UpdateProfilePage navigateToUpdateProfile() {
        log.info("Clicking on Update Contact Info Link and Navigating to Update Profile Page");
        click(updateContactInfoLink);
        return new UpdateProfilePage(driver);
    }
}
