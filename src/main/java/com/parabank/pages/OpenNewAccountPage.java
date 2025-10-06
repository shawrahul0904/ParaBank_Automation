package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenNewAccountPage extends BasePage {

    @FindBy(xpath = "//h1[text()='Open New Account']")
    private WebElement openAccountHeading;

    @FindBy(id = "type")
    private WebElement accountTypeDropdown;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Open New Account']")
    private WebElement openNewAccountButton;

    @FindBy(xpath = "//h1[text()='Account Opened!']")
    private WebElement accountOpenedHeading;

    @FindBy(xpath = "//a[@id='newAccountId']")
    private WebElement newAccountIdLink;

    private Log log = new Log(OpenNewAccountPage.class);

    public OpenNewAccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpenNewAccountPageDisplayed() {
        log.info("Checking if Open New Account page heading is displayed");
        return openAccountHeading.isDisplayed();
    }

    public void selectAccountType(String type) {
        log.info("Selecting account type: " + type);
        selectByVisibleText(accountTypeDropdown, type);
    }

    public void selectFromAccount(int index) {
        log.info("Selecting funding account: " + index);
        selectByIndex(fromAccountDropdown, index);
    }

    public void clickOpenNewAccount() {
        log.info("Clicking 'Open New Account' button");
        click(openNewAccountButton);
    }

    public boolean isAccountOpenedMessageDisplayed() {

        waitForElementVisible(accountOpenedHeading);
        return accountOpenedHeading.isDisplayed();
    }

    public String getNewAccountId() {
        String accId = newAccountIdLink.getText();
        log.info("New Account ID displayed: " + accId);
        return accId;
    }

    public AccountDetailsPage clickNewAccountId() {
        log.info("Clicking new account ID link");
        click(newAccountIdLink);
        return new AccountDetailsPage(driver);
    }
}
