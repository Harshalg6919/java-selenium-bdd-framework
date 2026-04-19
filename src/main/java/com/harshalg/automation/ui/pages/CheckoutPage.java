package com.harshalg.automation.ui.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(css = "[data-test='firstName']")
    private WebElement firstNameInput;

    @FindBy(css = "[data-test='lastName']")
    private WebElement lastNameInput;

    @FindBy(css = "[data-test='postalCode']")
    private WebElement zipCodeInput;

    @FindBy(css = "[data-test='continue']")
    private WebElement continueButton;

    @FindBy(css = "[data-test='finish']")
    private WebElement finishButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(css = ".complete-header")
    private WebElement confirmationMessage;

    public void fillShippingInfo(String firstName, String lastName, String zipCode) {
        if (firstName != null && !firstName.isEmpty()) type(firstNameInput, firstName);
        if (lastName != null && !lastName.isEmpty())   type(lastNameInput, lastName);
        if (zipCode != null && !zipCode.isEmpty())     type(zipCodeInput, zipCode);
    }

    public void continueCheckout() {
        click(continueButton);
    }

    public void finishCheckout() {
        click(finishButton);
    }

    public String getConfirmationMessage() {
        return textOf(confirmationMessage);
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }
}
