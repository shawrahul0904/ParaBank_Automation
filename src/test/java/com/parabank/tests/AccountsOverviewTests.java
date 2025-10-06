package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.*;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import com.parabank.utils.ConfigReader;

public class AccountsOverviewTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;

    private Log log = new Log(AccountsOverviewTests.class);

    public static double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }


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

    }

    @Test(priority = 1, description = "Verify Accounts Overview page displays correctly after login")
    public void testAccountsOverviewDisplay() {

        Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(),
                "Accounts Overview page not displayed after login");
    }


    @Test(priority = 2, description = "Verify total balance equals sum of all accounts")
    public void testTotalBalanceCalculation() {


        log.info("Calculating Sum of all the available Account balances:");
        double calculatedSum = roundToTwoDecimals(accountsPage.getSumOfAllAccountBalances());
        double displayedTotal = roundToTwoDecimals(accountsPage.getDisplayedTotalBalance());

        Assert.assertEquals(calculatedSum, displayedTotal,
                "Mismatch! Calculated sum: " + calculatedSum + " vs Displayed total: " + displayedTotal);

        log.info(" Total Balance-> " + displayedTotal + "  =  Calculated Sum-> " + calculatedSum );
    }




    @Test(priority = 4,description = "Verify update profile info")
    public void testUpdateProfile() {
        UpdateProfilePage profilePage = accountsPage.navigateToUpdateProfile();
        profilePage.updateProfile("hunter","789456", "45785");
        log.info("Successful Message : " + profilePage.getUpdateMessage());

        Assert.assertTrue(profilePage.getUpdateMessage().contains("Your updated address and phone number have been added to the system"),
                "Profile update message not shown");
    }


    @Test(priority = 5,description = "Verify loan request functionality")
    public void testLoanRequest() {
//        RequestLoanPage loanPage = accountsPage.navigateToRequestLoan();
//        loanPage.requestLoan("50", "50", 1);
//        if(loanPage.loanApproved()) {
//            log.info(loanPage.getApprovedStatus());
//        } else {
//            log.error(loanPage.getFailedStatus());
//        }

        RequestLoanPage loanPage = accountsPage.navigateToRequestLoan();
        loanPage.requestLoan("50", "50", 1);

        String status = loanPage.getLoanStatus();

        if (loanPage.isLoanApproved()) {
            log.info(" Loan Approved: " + status);
        } else if (loanPage.isLoanDenied()) {
            log.warn(" Loan Denied: " + status);
        } else {
            log.error(" No loan status message found!");
        }

    }


    @AfterClass
    public void tearDown() {
        log.info("Test completed, Quiting driver.");
        DriverManager.quitDriver();
    }
}
