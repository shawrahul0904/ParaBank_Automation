package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class UiResponseTests {

    private WebDriver driver;
    private Log log = new Log(UiResponseTests.class);

    @BeforeClass
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
    }

    @Test(priority = 1, description = "Verify desktop responsiveness (1920x1080)")
    public void testDesktopView() {
        driver.manage().window().setSize(new Dimension(1920, 1080));
        log.info("Testing desktop view 1920x1080");

        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed(),
                "Username field not visible in desktop view");
    }

    @Test(priority = 2, description = "Verify tablet responsiveness (1024x768)")
    public void testTabletView() {
        driver.manage().window().setSize(new Dimension(1024, 768));
        log.info("Testing tablet view 1024x768");

        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed(),
                "Username field not visible in tablet view");
    }

    @Test(priority = 3, description = "Verify mobile responsiveness (375x812)")
    public void testMobileView() {
        driver.manage().window().setSize(new Dimension(375, 812));
        log.info("Testing mobile view 375x812");

        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed(),
                "Username field not visible in mobile view");
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
