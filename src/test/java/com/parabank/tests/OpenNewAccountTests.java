package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.OpenNewAccountPage;
import com.parabank.pages.AccountDetailsPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class OpenNewAccountTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;
    private OpenNewAccountPage openAccountPage;
    private AccountDetailsPage accountDetailsPage;
    private Log log = new Log(OpenNewAccountTests.class);

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Verify new account opening process")
    public void testOpenNewAccount() {
        log.info("===== Starting Open New Account Test =====");


        String username = ConfigReader.getProperty("default.username");
        String password = ConfigReader.getProperty("default.password");
        log.info("Loging with valid credentials: " );

        accountsPage = loginPage.validLogin(username, password);
        Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(),
                "Login failed! Accounts Overview not displayed");


        openAccountPage = accountsPage.navigateToOpenNewAccount();
        Assert.assertTrue(openAccountPage.isOpenNewAccountPageDisplayed(),
                "Open New Account page not displayed");


        openAccountPage.selectAccountType("SAVINGS");
        openAccountPage.selectFromAccount(1);
        openAccountPage.clickOpenNewAccount();


        Assert.assertTrue(openAccountPage.isAccountOpenedMessageDisplayed(),
                "Account opened confirmation not displayed");

        String newAccountId = openAccountPage.getNewAccountId();
        Assert.assertNotNull(newAccountId, "New Account ID not displayed");
        log.info("New Account created with ID: " + newAccountId);


        accountDetailsPage = openAccountPage.clickNewAccountId();
        Assert.assertTrue(accountDetailsPage.isAccountDetailsDisplayed(),
                "New Account Details page not displayed");

        log.info("===== Open New Account Test Passed =====");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
