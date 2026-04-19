package com.harshalg.automation.stepdefs.api;

import com.harshalg.automation.api.clients.BookingClient;
import com.harshalg.automation.config.ConfigReader;
import com.harshalg.automation.context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class AuthSteps {

    private final BookingClient client = new BookingClient();
    private final ScenarioContext context;

    public AuthSteps(ScenarioContext context) {
        this.context = context;
    }

    @When("I request an auth token with valid credentials")
    public void i_request_auth_with_valid_creds() {
        Response response = client.authenticate();
        context.set("response", response);
    }

    @When("I request an auth token with username {string} and password {string}")
    public void i_request_auth_with(String username, String password) {
        Response response = client.authenticate(username, password);
        context.set("response", response);
    }

    @Given("I have a valid auth token")
    public void i_have_a_valid_auth_token() {
        Response response = client.authenticate();
        Assert.assertEquals(response.getStatusCode(), 200, "Auth failed: " + response.getBody().asString());
        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Expected non-null token");
        context.set("token", token);
    }

    @Then("the response status code should be {int}")
    public void response_status_should_be(int expected) {
        Response response = context.get("response");
        Assert.assertEquals(response.getStatusCode(), expected);
    }

    @Then("the response should contain a non-empty token")
    public void response_should_contain_token() {
        Response response = context.get("response");
        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token);
        Assert.assertFalse(token.isEmpty(), "Token should not be empty");
    }

    @Then("the response should not contain a token")
    public void response_should_not_contain_token() {
        Response response = context.get("response");
        String token = response.jsonPath().getString("token");
        Assert.assertNull(token, "Expected no token for invalid credentials");
    }
}
