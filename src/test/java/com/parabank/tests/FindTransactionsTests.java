package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.FindTransactionsPage;
import com.parabank.pages.LoginPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FindTransactionsTests {
    AccountsOverviewPage accountsPage;
    LoginPage loginPage;
    private Log log = new Log(FindTransactionsTests.class);


    @BeforeClass
    public void setUp() {
        WebDriver driver = DriverManager.getDriver();
        log.info("Navigating to URL: https://parabank.parasoft.com/parabank/index.htm");
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);
        String username = ConfigReader.getProperty("default.username");
        String password = ConfigReader.getProperty("default.password");
        log.info("Loging with valid credentials: " );

        accountsPage = loginPage.validLogin(username, password);

    }


    @Test(priority =1, description = "Verify find transactions by Date")
    public void testFindTransactionByDate() {

        FindTransactionsPage findPage = accountsPage.navigateToFindTransactions();
        DateTimeFormatter FormatTer = DateTimeFormatter.ofPattern("MM-dd-yyyy");

        LocalDate currentDate = LocalDate.now();

        String formattedDate = currentDate.format(FormatTer);
        findPage.searchByDate(formattedDate);

        if (findPage.hasResults()) {
            log.info(" Transactions found for date: " + formattedDate);
        } else {
            log.warn(" No transactions found for date: " + formattedDate);
        }

    }

    @AfterClass
    public void tearDownClass() {
        DriverManager.quitDriver();
    }
}
