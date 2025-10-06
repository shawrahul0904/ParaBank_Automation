package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.RegistrationPage;
import com.parabank.data.TestDataProvider;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class RegistrationsTests {

    private WebDriver driver;
    private RegistrationPage registrationPage;
    private Log log = new Log(RegistrationsTests.class);

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        log.info("Navigating to URL: https://parabank.parasoft.com/parabank/register.htm");
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
        registrationPage = new RegistrationPage(driver);
    }



    @Test(dataProvider = "RegistrationData", dataProviderClass = TestDataProvider.class,
            description = "Verify new customer registration with multiple data sets from Excel")
    public void testCustomerRegistration(String firstName, String lastName, String address,
                                         String city, String state, String zip, String phone,
                                         String ssn, String username, String password) {


        String uniqueUser = username + System.currentTimeMillis();

        registrationPage.registerNewCustomer(firstName, lastName, address, city, state,
                zip, phone, ssn, uniqueUser, password);

        String successMessage = registrationPage.getSuccessMessage();
        log.info("Captured Success Message: "  + successMessage);

        Assert.assertTrue(successMessage.contains("Your account was created successfully"),
                "Registration failed! Actual: " + successMessage);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
        log.info("Closing the browser after test execution.");
    }
}
