package com.parabank.pages;

import com.parabank.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class ContactPage extends BasePage {

    @FindBy(linkText = "Contact")
    private WebElement contactLink;

    @FindBy(name = "name") private WebElement nameField;
    @FindBy(name = "email") private WebElement emailField;
    @FindBy(name = "phone") private WebElement phoneField;
    @FindBy(name = "message") private WebElement messageField;
    @FindBy(css = "input.button") private WebElement sendButton;
    @FindBy(css = "div#rightPanel p") private WebElement confirmationMsg;

    private Log log = new Log(ContactPage.class);

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public void submitContactForm(String name, String email, String phone, String message) {
        type(nameField, name);
        log.info("Entered Name: " + name);
        type(emailField, email);
        log.info("Entered email: " + email);
        type(phoneField, phone);
        log.info("Entered phone: " + phone);
        type(messageField, message);
        log.info("Entered message: " + message);
        click(sendButton);
        log.info("Clicked on send");
    }

    public String getConfirmationMessage() {
        String msg = confirmationMsg.getText().trim();
        log.info("Confirmation Message: " + msg);
        return msg;
    }


}
