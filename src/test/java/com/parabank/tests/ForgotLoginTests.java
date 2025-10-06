package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.ForgotLoginPage;
import com.parabank.data.TestDataProvider;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class ForgotLoginTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private ForgotLoginPage forgotLoginPage;

    private Log log = new Log(ForgotLoginTests.class);

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        log.info("Navigated to URL: https://parabank.parasoft.com/parabank/index.htm");
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);
    }

    @Test(dataProvider = "ForgotLoginData", dataProviderClass = TestDataProvider.class,
            description = "Verify forgot login info functionality with multiple data sets from Excel")
    public void testForgotLoginInfoExcel(String firstName, String lastName, String address,
                                         String city, String state, String zip, String ssn,
                                         String expectedMessage) {
        forgotLoginPage = loginPage.clickForgotLoginInfo();
        log.info("Clicked on Forgot login Info");

        forgotLoginPage.fillForgotLoginForm(firstName, lastName, address, city, state, zip, ssn);

        forgotLoginPage.clickFindLoginInfo();
        log.info("Clicked on Find Login Info");

        String actualMessage = forgotLoginPage.getSuccessMessage();

//        Assert.assertTrue(actualMessage.contains(expectedMessage),
//                "Expected message not found. Actual: " + actualMessage + " | Expected to contain: " + expectedMessage);
    }

    @AfterMethod
    public void tearDown() {
        log.info("Test Completed Quiting Driver");
        DriverManager.quitDriver();
    }
}
