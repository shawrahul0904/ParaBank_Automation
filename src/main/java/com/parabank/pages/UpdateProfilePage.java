package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UpdateProfilePage extends BasePage {
    @FindBy(linkText = "Update Contact Info") private WebElement updateProfileLink;


    @FindBy(id = "customer.phoneNumber") private WebElement phoneField;
    @FindBy(id = "customer.address.zipCode") private WebElement zipCodeField;
    @FindBy(xpath = "//input[@value='Update Profile']") private WebElement updateButton;
    @FindBy(css = "div#rightPanel p") private WebElement updateMsg;
    @FindBy(id = "customer.firstName") private WebElement firstNameField;

    private Log log = new Log(UpdateProfilePage.class);

    public UpdateProfilePage(WebDriver driver) {
        super(driver);
    }

    public void updateProfile(String phone, String zipCode, String firstname) {
        type(firstNameField,firstname);
        log.info("Entered First Name: " + firstname);
        type(phoneField, phone);
        log.info("Entered Phone No: " + phone);
        type(zipCodeField, zipCode);
        log.info("Entered Zip Code: " + zipCode);
        click(updateButton);
        log.info("Clicked on Update Button.");
    }

    public String getUpdateMessage() {
        waitForElementVisible(updateMsg);
        return updateMsg.getText().trim();
    }

}
