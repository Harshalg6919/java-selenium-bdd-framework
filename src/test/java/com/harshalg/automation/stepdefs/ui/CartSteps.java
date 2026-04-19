package com.harshalg.automation.stepdefs.ui;

import com.harshalg.automation.ui.pages.InventoryPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class CartSteps {

    private final InventoryPage inventory = new InventoryPage();

    @When("I add {string} to the cart")
    public void i_add_to_cart(String itemName) {
        inventory.addItemToCart(itemName);
    }

    @Given("I have added {string} to the cart")
    public void i_have_added_to_cart(String itemName) {
        inventory.addItemToCart(itemName);
    }

    @When("I add the following items to the cart:")
    public void i_add_following_items(DataTable table) {
        List<String> items = table.asList();
        for (String item : items) {
            inventory.addItemToCart(item);
        }
    }

    @When("I remove {string} from the cart")
    public void i_remove_from_cart(String itemName) {
        inventory.removeItemFromCart(itemName);
    }

    @Then("the cart badge should show {string}")
    public void cart_badge_should_show(String expectedCount) {
        Assert.assertEquals(inventory.getCartBadgeCount(), expectedCount);
    }

    @Then("the cart badge should not be visible")
    public void cart_badge_should_not_be_visible() {
        Assert.assertFalse(inventory.isCartBadgeVisible(), "Cart badge should not be visible");
    }
}
