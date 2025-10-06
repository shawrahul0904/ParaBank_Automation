package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    private Log log = new Log(LoginPage.class);

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "input[value='Log In']")
    private WebElement loginButton;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(className = "error")
    private WebElement errorMessage;

    @FindBy(linkText = "Forgot login info?")
    private WebElement forgotLoginLink;

    @FindBy(xpath = "//a[normalize-space()='Log Out']")
    private WebElement logOutButton;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }


    public AccountsOverviewPage validLogin(String username, String password) {

        type(usernameField, username);
        log.debug("Entered username: " + username);

        type(passwordField, password);
        log.debug("Entered password: " + password);

        click(loginButton);
        log.info("Clicked on Login button");

        return new AccountsOverviewPage(driver);
    }


    public void invalidLogin(String username, String password) {

        type(usernameField, username);
        log.debug("Entered invalid username: " + username);

        type(passwordField, password);
        log.debug("Entered invalid password: " + password);

        click(loginButton);
        log.info("Clicked on Login button");

    }


    public String getErrorMessage() {
        waitForElementVisible(errorMessage);
        String msg = errorMessage.getText();
        log.warn("Error message displayed: " + msg);
        return msg;
    }


    public RegistrationPage clickRegister() {
        click(registerLink);
        return new RegistrationPage(driver);
    }

    public boolean isLoginFormDisplayed() {
        log.info("Checking if login form is displayed");
        return usernameField.isDisplayed() && passwordField.isDisplayed();
    }

    public ForgotLoginPage clickForgotLoginInfo() {
        log.info("Clicking on 'Forgot login info?' link");
        click(forgotLoginLink);
        return new ForgotLoginPage(driver);
    }

    public boolean isUserLoggedIn() {
        try {
            waitForElementVisible(logOutButton);
            return logOutButton.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

}
