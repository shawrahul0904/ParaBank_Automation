package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.ContactPage;
import com.parabank.pages.LoginPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class ContactUsTests {
    private WebDriver driver;
    private AccountsOverviewPage accountsPage;
    private LoginPage loginPage ;
    private Log log = new Log(ContactUsTests.class);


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

    @Test(priority = 1,description = "Verify contactUs form submission")
    public void testContactFormSubmission() {

        ContactPage contactPage = accountsPage.navigateToContact();
        contactPage.submitContactForm("John Doe", "john@test.com", "1234567890", "Need help with my account");

        Assert.assertTrue(contactPage.getConfirmationMessage().contains("Thank you"),
                "Contact form submission confirmation missing");
    }

    @AfterClass
    public void tearDown() {
        log.info("Test completed, Quiting driver.");
        DriverManager.quitDriver();
    }


}
