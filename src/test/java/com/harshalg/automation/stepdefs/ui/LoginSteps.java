package com.harshalg.automation.stepdefs.ui;

import com.harshalg.automation.ui.pages.InventoryPage;
import com.harshalg.automation.ui.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class LoginSteps {

    private static final Map<String, String[]> USERS = Map.of(
            "standard_user",   new String[]{"standard_user",   "secret_sauce"},
            "locked_out_user", new String[]{"locked_out_user", "secret_sauce"},
            "problem_user",    new String[]{"problem_user",    "secret_sauce"}
    );

    private final LoginPage loginPage = new LoginPage();

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.open();
    }

    @When("I log in as {string}")
    public void i_log_in_as(String userKey) {
        String[] creds = USERS.get(userKey);
        Assert.assertNotNull(creds, "Unknown test user: " + userKey);
        loginPage.login(creds[0], creds[1]);
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_credentials(String username, String password) {
        loginPage.login(username, password);
    }

    @When("I click the login button")
    public void i_click_the_login_button() {
        // Click is performed inside LoginPage.login(); this step keeps Gherkin readable.
    }

    @Then("I should see the products page")
    public void i_should_see_the_products_page() {
        InventoryPage inventory = new InventoryPage();
        Assert.assertEquals(inventory.getTitle(), "Products");
    }

    @Then("I should see an error message containing {string}")
    public void i_should_see_error_containing(String expectedText) {
        Assert.assertTrue(loginPage.isErrorVisible(), "Expected error message to be visible");
        Assert.assertTrue(
                loginPage.getErrorMessage().toLowerCase().contains(expectedText.toLowerCase()),
                "Expected error to contain: " + expectedText + ", actual: " + loginPage.getErrorMessage()
        );
    }

    @Given("I am logged in as {string}")
    public void i_am_logged_in_as(String userKey) {
        String[] creds = USERS.get(userKey);
        Assert.assertNotNull(creds, "Unknown test user: " + userKey);
        loginPage.open();
        loginPage.login(creds[0], creds[1]);
    }
}
