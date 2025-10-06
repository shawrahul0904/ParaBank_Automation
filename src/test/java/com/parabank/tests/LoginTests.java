package com.parabank.tests;

import com.parabank.data.TestDataProvider;
import com.parabank.pages.ForgotLoginPage;
import com.parabank.pages.RegistrationPage;
import com.parabank.utils.Log;
import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Objects;

public class LoginTests {

    private WebDriver driver;
    private ForgotLoginPage forgotLoginPage;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;
    private Log log = new Log(LoginTests.class);

    @BeforeClass
    public void setup() {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        driver.get(ConfigReader.getProperty("url"));

        log.info("Browser launched and navigated to URL: " + ConfigReader.getProperty("url"));
    }

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        log.info("Starting test: Verify successful login with valid credentials");

        accountsPage = loginPage.validLogin("john", "demo");
        log.info("Login attempt with username: john");

        boolean isDisplayed = accountsPage.isAccountsOverviewDisplayed();
        log.info("Checking if Accounts Overview page is displayed: " + isDisplayed);

        Assert.assertTrue(isDisplayed, "Login failed! Accounts Overview was not displayed.");
        log.info("Test passed: User successfully logged in and Accounts Overview displayed.");
    }
    @Test(priority = 2, description = "Verify Logout functionality ")
    public void logOutTest() {

        log.info("Clicked on Logout Button.");
        loginPage = accountsPage.logout();

        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Logout failed! Login form not displayed.");
        log.info("Logout verified successfully, Login form displayed");

        log.info("===== Logout Test Passed =====");

    }

    @Test(priority = 3, description = "Verify login with invalid credentials")
    public void testInvalidLogin() {
        log.info("Starting test: Verify login with invalid credentials");

        loginPage.invalidLogin("wrongUsername", "wrongPassword");
        log.info("Login attempt with invalid username and password");


        if (Objects.requireNonNull(driver.getTitle()).equalsIgnoreCase("Accounts Overview")) {
            log.warn("Logged in with invalid Credentials. ");
        } else {
            log.info("Not able to login with Invalid Credentials.");
        }

    }


    public void testNavigateToRegistration() {
        RegistrationPage registrationPage = loginPage.clickRegister();
        Assert.assertTrue(registrationPage.isAt(), "Failed to navigate to Registration page!");
    }

        @AfterClass
        public void tearDown () {
            log.info("Closing the browser after test execution.");
            DriverManager.quitDriver();
        }
    }

