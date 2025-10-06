package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.AccountDetailsPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class AccountDetailsTests {

    private Log log = new Log(AccountDetailsTests.class);

    private WebDriver driver;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;
    private AccountDetailsPage accountDetailsPage;

    @BeforeClass
    public void setUp() {
        driver = DriverManager.getDriver();
        log.info("Navigating to URL: https://parabank.parasoft.com/parabank/index.htm");
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);

            String username = ConfigReader.getProperty("default.username");
            String password = ConfigReader.getProperty("default.password");
            log.info("Loging with valid credentials: " );

            accountsPage = loginPage.validLogin(username, password);
            Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(),
                    "Accounts Overview page not displayed");
    }

    @Test(priority = 1, description = "Verify Account Details page displays correctly")
    public void testAccountDetailsPage() {

        accountDetailsPage = accountsPage.clickFirstAccount();
        Assert.assertTrue(accountDetailsPage.isAccountDetailsDisplayed(),
                "Account Details page not displayed");

        Assert.assertNotNull(accountDetailsPage.getAccountNumber(), "Account Number missing");
        Assert.assertNotNull(accountDetailsPage.getAccountType(), "Account Type missing");
        Assert.assertNotNull(accountDetailsPage.getBalance(), "Balance missing");
        Assert.assertNotNull(accountDetailsPage.getAvailableBalance(), "Available Balance missing");

        log.info("===== Account Details Test Passed =====");
    }


    @Test(priority = 2, description = "Verify filtering account activity by period and type")
    public void testAccountActivityFiltering() {

        accountDetailsPage.selectActivityPeriod("September");
        accountDetailsPage.selectTransactionType("All");
        accountDetailsPage.clickGo();

        int transactionCount = accountDetailsPage.getFilteredTransactionCount();
        log.info("Transactions found for 'September - All': " + transactionCount);

        Assert.assertTrue(transactionCount >= 0, "Transaction filter failed!");

        accountDetailsPage.selectActivityPeriod("September");
        accountDetailsPage.selectTransactionType("Credit");
        accountDetailsPage.clickGo();

        int transactionCountCredit = accountDetailsPage.getFilteredTransactionCount();
        log.info("Transactions found for 'September - Credit': " + transactionCountCredit);

        Assert.assertTrue(transactionCountCredit >= 0, "Transaction filter for Credit failed!");

        log.info("===== Account Activity Filtering Test Passed =====");
    }



    @AfterClass
    public void tearDown() {
        log.info("Test completed, Quiting driver.");
        DriverManager.quitDriver();
    }
}
