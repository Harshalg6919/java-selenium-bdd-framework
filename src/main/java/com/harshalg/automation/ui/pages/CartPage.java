package com.harshalg.automation.ui.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = "[data-test='checkout']")
    private WebElement checkoutButton;

    public void proceedToCheckout() {
        click(checkoutButton);
    }
}
