package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

    @FindBy(id = "customer.firstName") private WebElement firstName;
    @FindBy(id = "customer.lastName") private WebElement lastName;
    @FindBy(id = "customer.address.street") private WebElement address;
    @FindBy(id = "customer.address.city") private WebElement city;
    @FindBy(id = "customer.address.state") private WebElement state;
    @FindBy(id = "customer.address.zipCode") private WebElement zipCode;
    @FindBy(id = "customer.phoneNumber") private WebElement phone;
    @FindBy(id = "customer.ssn") private WebElement ssn;
    @FindBy(id = "customer.username") private WebElement username;
    @FindBy(id = "customer.password") private WebElement password;
    @FindBy(id = "repeatedPassword") private WebElement confirmPassword;
    @FindBy(css = "input[value='Register']") private WebElement registerButton;
    @FindBy(css = "div#rightPanel p") private WebElement successMessage;
    @FindBy(xpath = "//h1[text()='Signing up is easy!']")
    private WebElement registrationHeading;


    private Log log = new Log(RegistrationPage.class);

    public boolean isAt() {
        return registrationHeading.isDisplayed();
    }


    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void registerNewCustomer(String fName, String lName, String addr, String cityName,
                                    String stateName, String zip, String phoneNo, String ssnVal,
                                    String user, String pass) {

        type(firstName, fName);
        log.debug("Entered First Name: " + fName);
        type(lastName, lName);
        log.debug("Entered Last Name: " + lName);
        type(address, addr);
        log.debug("Entered Address: " + addr);
        type(city, cityName);
        log.debug("Entered City: " + cityName);
        type(state, stateName);
        log.debug("Entered State: " + stateName);
        type(zipCode, zip);
        log.debug("Entered Zip Code: " + zip);
        type(phone, phoneNo);
        log.debug("Entered Phone No: " + phoneNo);
        type(ssn, ssnVal);
        log.debug("Entered SSN: " + ssnVal);
        type(username, user);
        log.debug("Entered Username: " + user);
        type(password, pass);
        log.debug("Entered Password: " + pass);
        type(confirmPassword, pass);
        log.debug("Entered Confirm Password: " + pass);
        click(registerButton);
        log.info("Clicked on Registered button.");
    }

    public String getSuccessMessage() {
        return successMessage.getText().trim();
    }
}
