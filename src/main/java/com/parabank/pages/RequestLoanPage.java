package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RequestLoanPage extends BasePage {

    @FindBy(linkText = "Request Loan") private WebElement requestLoanLink;

    @FindBy(xpath = "//input[@id='amount']") private WebElement loanAmountField;
    @FindBy(xpath = "//input[@id='downPayment']") private WebElement downPaymentField;
    @FindBy(xpath = "//select[@id='fromAccountId']") private WebElement fromAccountDropdown;
    @FindBy(css = "input.button") private WebElement applyButton;
    @FindBy(xpath = "//p[normalize-space()='Congratulations, your loan has been approved.']") private WebElement loanStatusMsg;
    @FindBy(xpath = "//p[contains(text(),'You do not have sufficient funds for the given dow')]")
    private WebElement loanRequestFailed;

    private Log log = new Log(RequestLoanPage.class);

    public RequestLoanPage(WebDriver driver) {
        super(driver);
    }

    public void requestLoan(String amount, String downPayment, int indexOfAccount) {
        type(loanAmountField, amount);
        log.info("Entered Loan amount: " + amount);
        type(downPaymentField, downPayment);
        log.info("Entered Down payment amount: " + downPayment);
        selectByIndex(fromAccountDropdown,indexOfAccount);
        log.info("Selected " + indexOfAccount + " index from Account dropdown");
        click(applyButton);
        log.info("Clicked Apply");
    }


    public String getLoanStatus() {
        if (isElementPresent(loanStatusMsg)) {
            waitForElementVisible(loanStatusMsg);
            return loanStatusMsg.getText().trim();
        } else if (isElementPresent(loanRequestFailed)) {
            waitForElementVisible(loanRequestFailed);
            return loanRequestFailed.getText().trim();
        }
        return "No loan status found";
    }

    public boolean isLoanApproved() {
        return isElementPresent(loanStatusMsg);
    }

    public boolean isLoanDenied() {
        return isElementPresent(loanRequestFailed);
    }


}
