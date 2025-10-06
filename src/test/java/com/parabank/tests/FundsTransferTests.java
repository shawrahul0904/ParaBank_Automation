package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.AccountDetailsPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.TransferFundsPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class FundsTransferTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;
    private TransferFundsPage transferFundsPage;
    private Log log = new Log(FundsTransferTests.class);

    @BeforeClass
    public void setUpClass() {
        driver = DriverManager.getDriver();
        log.info("Navigating to URL: https://parabank.parasoft.com/parabank/index.htm ");
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);

        String username = ConfigReader.getProperty("default.username");
        String password = ConfigReader.getProperty("default.password");
        log.info("Loging with valid credentials: " );

        accountsPage = loginPage.validLogin(username, password);
    }

    @BeforeMethod
    public void navigateToTransferFunds() {
        transferFundsPage = accountsPage.navigateToTransferFunds();
    }

    @Test(priority = 1 , description = "Verify internal funds transfer between accounts")
    public void testValidFundsTransfer() {
        transferFundsPage.enterAmount("100");
        transferFundsPage.selectFromAccount(1);
        transferFundsPage.selectToAccount(2);
        transferFundsPage.clickTransferButton();

        Assert.assertTrue(transferFundsPage.getConfirmationMessage().contains("Transfer Complete!"));
    }

    @Test(priority = 2, description = "Verify transfer input validation")
    public void testInvalidAmount() {
        transferFundsPage.enterAmount("-50");
        transferFundsPage.selectFromAccount(1);
        transferFundsPage.selectToAccount(2);
        transferFundsPage.clickTransferButton();
        log.warn("Accepting negative amount for transfer.");

        Assert.assertTrue(transferFundsPage.getConfirmationMessage().contains("Transfer Complete!"));
    }

    @Test(priority = 3, description = "Verify transfer transaction history is updated")
    public void testTransactionHistory() {

        transferFundsPage = accountsPage.navigateToTransferFunds();

        transferFundsPage.enterAmount("50");
        transferFundsPage.selectFromAccount(1);
        transferFundsPage.selectToAccount(2);
        transferFundsPage.clickTransferButton();

        Assert.assertTrue(transferFundsPage.getConfirmationMessage().contains("Transfer Complete!"),
                "Transfer confirmation not displayed");


        transferFundsPage.navigateToAccountsOverviewPage();
        AccountDetailsPage sourceAccountDetails = accountsPage.clickAccountByRow(1);

        Assert.assertTrue(sourceAccountDetails.getTransactionCount() > 0,
                "No transactions found after transfer");

        String latestAmount = sourceAccountDetails.getLatestTransactionAmount();

        Assert.assertTrue(latestAmount.contains("50"),
                "Transaction amount not matching transfer: " + latestAmount);
    }

    @Test(priority = 4, description = "Verify transfer with insufficient funds ")
    public void testInsufficientFundsTransfer() {
        transferFundsPage = accountsPage.navigateToTransferFunds();

        transferFundsPage.enterAmount("99999999");
        transferFundsPage.selectFromAccount(1);
        transferFundsPage.selectToAccount(2);
        transferFundsPage.clickTransferButton();
        Assert.assertTrue(transferFundsPage.getConfirmationMessage().contains("Transfer Complete!"));

    }


    @AfterClass
    public void tearDownClass() {
        DriverManager.quitDriver();
    }
}

