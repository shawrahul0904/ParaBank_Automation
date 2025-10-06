package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotLoginPage extends BasePage {

    @FindBy(id = "firstName") private WebElement firstName;
    @FindBy(id = "lastName") private WebElement lastName;
    @FindBy(id = "address.street") private WebElement address;
    @FindBy(id = "address.city") private WebElement city;
    @FindBy(id = "address.state") private WebElement state;
    @FindBy(id = "address.zipCode") private WebElement zipCode;
    @FindBy(id = "ssn") private WebElement ssn;
    @FindBy(css = "input[value='Find My Login Info']") private WebElement findLoginButton;
    @FindBy(css = "div#rightPanel p") private WebElement successMessage;


    private Log log = new Log(ForgotLoginPage.class);

    public ForgotLoginPage(WebDriver driver) {
        super(driver);
    }

    public void fillForgotLoginForm(String fName, String lName, String addr, String cityName,
                                    String stateName, String zip, String ssnVal) {
        log.info("Filling Forgot Login Info form");
        type(firstName, fName);
        type(lastName, lName);
        type(address, addr);
        type(city, cityName);
        type(state, stateName);
        type(zipCode, zip);
        type(ssn, ssnVal);
        log.info("Form filled with FirstName: " + fName + ", LastName: " + lName);
    }

    public void clickFindLoginInfo() {
        log.info("Clicking on 'Find My Login Info' button");
        click(findLoginButton);
    }

    public String getSuccessMessage() {
        String msg = successMessage.getText().trim();
        log.info("Captured message: " + msg);
        return msg;
    }
}
