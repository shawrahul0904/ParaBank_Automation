package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.STPrintErrorImpl;

import java.util.List;
import java.util.SimpleTimeZone;

public class FindTransactionsPage extends BasePage{

    @FindBy(linkText = "Find Transactions")
    private WebElement findTransactionsLink;

    @FindBy(id = "criteria.transactionId")
    private WebElement transactionIdField;

    @FindBy(id = "criteria.fromDate")
    private WebElement fromDateField;

    @FindBy(id = "criteria.amount")
    private WebElement amountField;

    @FindBy(css = "button[type='submit']")
    private WebElement findButton;

    @FindBy(xpath = "//table[@id='transactionTable']/tbody/tr")
    private List<WebElement> resultsRows;

    @FindBy(xpath = "//input[@id='amount']")
    private WebElement getFindByAmountField;

    @FindBy(xpath = "//button[@id='findByAmount']")
    private WebElement findByAmountButton;

    @FindBy(xpath = "//input[@id='transactionDate']")
    private WebElement findByDateField;

    @FindBy(xpath = "//button[@id='findByDate']")
    private WebElement findByDateButton;


    private Log log = new Log(FindTransactionsPage.class);

    public FindTransactionsPage(WebDriver driver) {
        super(driver);
    }

    public void searchByTransactionId(String id) {
        type(transactionIdField, id);
        click(findButton);
    }

    public void searchByAmount(String amount) {
        type(getFindByAmountField,amount);
        log.info("Entered: " + amount + " in Find by amount");
        click(findByAmountButton);
        log.info("Clicked on Find ");
    }

    public void searchByDate(String date) {
        type(findByDateField,date);
        log.info("Entered: " + date + " in Find by Date");
        click(findByDateButton);
        log.info("Clicked on Find ");
    }

    public boolean hasResults() {
        return !resultsRows.isEmpty();
    }

}
