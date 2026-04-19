package com.harshalg.automation.stepdefs.ui;

import com.harshalg.automation.ui.pages.CartPage;
import com.harshalg.automation.ui.pages.CheckoutPage;
import com.harshalg.automation.ui.pages.InventoryPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class CheckoutSteps {

    private final InventoryPage inventory = new InventoryPage();
    private final CartPage cart = new CartPage();
    private final CheckoutPage checkout = new CheckoutPage();

    @When("I navigate to the cart")
    public void i_navigate_to_the_cart() {
        inventory.navigateToCart();
    }

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        cart.proceedToCheckout();
    }

    @When("I enter shipping information:")
    public void i_enter_shipping_information(DataTable table) {
        Map<String, String> data = table.asMap();
        checkout.fillShippingInfo(data.get("firstName"), data.get("lastName"), data.get("zipCode"));
        checkout.continueCheckout();
    }

    @When("I submit shipping information with an empty first name")
    public void i_submit_shipping_with_empty_first_name() {
        checkout.fillShippingInfo("", "Doe", "94103");
        checkout.continueCheckout();
    }

    @When("I confirm the order")
    public void i_confirm_the_order() {
        checkout.finishCheckout();
    }

    @Then("I should see the order confirmation {string}")
    public void i_should_see_order_confirmation(String expected) {
        Assert.assertEquals(checkout.getConfirmationMessage(), expected);
    }

    @Then("I should see a checkout error {string}")
    public void i_should_see_checkout_error(String expected) {
        Assert.assertTrue(
                checkout.getErrorMessage().contains(expected),
                "Expected error to contain: " + expected
        );
    }
}
