package com.parabank.tests;

import com.parabank.data.TestDataProvider;
import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.BillPayPage;
import com.parabank.pages.AccountDetailsPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;



public class BillPayTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;
    private BillPayPage billPayPage;
    private Log log = new Log(BillPayTests.class);

    @BeforeClass
    public void setUpClass() {
        log.info("Opening " + ConfigReader.getProperty("browser")+" browser.");
        driver = DriverManager.getDriver();
        log.info("Navigating to URL: https://parabank.parasoft.com/parabank/index.htm");
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);

        String username = ConfigReader.getProperty("default.username");
        String password = ConfigReader.getProperty("default.password");
        log.info("Loging with valid credentials: " );
        accountsPage = loginPage.validLogin(username, password);
    }

    @BeforeMethod
    public void goToBillPay() {
        billPayPage = accountsPage.navigateToBillPay();
        Assert.assertTrue(billPayPage.isBillPayPageDisplayed(),
                "Bill Pay page not displayed");
    }

    @Test(priority = 1, dataProvider = "BillPayData", dataProviderClass = TestDataProvider.class,
            description = "Verify bill payments using payee details from Excel")
    public void testBillPayment(String payeeName, String address, String city, String state,
                                     String zip, String phone, String account, String amount,
                                     String expectedMessage) {

        billPayPage = accountsPage.navigateToBillPay();
        Assert.assertTrue(billPayPage.isBillPayPageDisplayed(), "Bill Pay page not displayed");

        billPayPage.fillPayeeDetails(payeeName, address, city, state, zip, phone, account);
        billPayPage.enterAmount(amount);
        billPayPage.selectFromAccount(0);
        billPayPage.clickSendPayment();


        String actualMessage = billPayPage.getConfirmationMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Mismatch! Expected: " + expectedMessage + " | Actual: " + actualMessage);
    }

    @Test(priority = 2, description = "Verify bill pay input validation")
    public void testBillPayInputValidation() {
        billPayPage.fillPayeeDetails("", "", "", "", "", "", ""); // empty fields
        billPayPage.enterAmount(""); // no amount
        billPayPage.clickSendPayment();

        String message = billPayPage.getErrorMessage();
        Assert.assertTrue(message.toLowerCase().contains("empty") ,
                "Validation not working for invalid payee details");
    }


    @AfterClass
    public void tearDownClass() {
        DriverManager.quitDriver();
    }
}
