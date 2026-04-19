package com.harshalg.automation.stepdefs.api;

import com.harshalg.automation.api.clients.BookingClient;
import com.harshalg.automation.api.models.Booking;
import com.harshalg.automation.api.models.BookingDates;
import com.harshalg.automation.context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Map;

public class BookingSteps {

    private final BookingClient client = new BookingClient();
    private final ScenarioContext context;

    public BookingSteps(ScenarioContext context) {
        this.context = context;
    }

    @When("I create a booking with:")
    public void i_create_a_booking_with(io.cucumber.datatable.DataTable table) {
        Map<String, String> data = table.asMap();
        Booking booking = Booking.builder()
                .firstname(data.get("firstname"))
                .lastname(data.get("lastname"))
                .totalprice(Integer.parseInt(data.get("totalprice")))
                .depositpaid(Boolean.parseBoolean(data.get("depositpaid")))
                .bookingdates(new BookingDates("2026-01-01", "2026-01-05"))
                .additionalneeds(data.get("additionalneeds"))
                .build();

        Response response = client.createBooking(booking);
        context.set("response", response);
        context.set("createdBooking", booking);
        if (response.getStatusCode() == 200) {
            context.set("bookingId", response.jsonPath().getInt("bookingid"));
        }
    }

    @Then("the response body should contain the created booking details")
    public void response_should_contain_booking_details() {
        Response response = context.get("response");
        Booking created = context.get("createdBooking");
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"), created.getFirstname());
        Assert.assertEquals(response.jsonPath().getString("booking.lastname"), created.getLastname());
        Assert.assertNotNull(response.jsonPath().get("bookingid"));
    }

    @Given("I have created a booking")
    public void i_have_created_a_booking() {
        Booking booking = Booking.builder()
                .firstname("Harshal")
                .lastname("Gangurde")
                .totalprice(200)
                .depositpaid(true)
                .bookingdates(new BookingDates("2026-02-01", "2026-02-05"))
                .additionalneeds("Lunch")
                .build();

        Response response = client.createBooking(booking);
        Assert.assertEquals(response.getStatusCode(), 200, "Setup: booking creation failed");
        int bookingId = response.jsonPath().getInt("bookingid");
        context.set("bookingId", bookingId);
        context.set("createdBooking", booking);
    }

    @When("I retrieve the booking by its ID")
    public void i_retrieve_the_booking_by_id() {
        int bookingId = context.get("bookingId");
        Response response = client.getBookingById(bookingId);
        context.set("response", response);
    }

    @Then("the retrieved booking should match the created booking")
    public void retrieved_booking_should_match_created() {
        Response response = context.get("response");
        Booking created = context.get("createdBooking");
        Assert.assertEquals(response.jsonPath().getString("firstname"), created.getFirstname());
        Assert.assertEquals(response.jsonPath().getString("lastname"), created.getLastname());
    }

    @When("I update the booking's first name to {string}")
    public void i_update_booking_firstname_to(String newFirstName) {
        int bookingId = context.get("bookingId");
        Booking original = context.get("createdBooking");
        String token = context.get("token");
        Booking updated = Booking.builder()
                .firstname(newFirstName)
                .lastname(original.getLastname())
                .totalprice(original.getTotalprice())
                .depositpaid(original.getDepositpaid())
                .bookingdates(original.getBookingdates())
                .additionalneeds(original.getAdditionalneeds())
                .build();
        Response response = client.updateBooking(bookingId, updated, token);
        context.set("response", response);
    }

    @Then("the booking's first name should be {string}")
    public void booking_firstname_should_be(String expected) {
        Response response = context.get("response");
        Assert.assertEquals(response.jsonPath().getString("firstname"), expected);
    }

    @When("I delete the booking")
    public void i_delete_the_booking() {
        int bookingId = context.get("bookingId");
        String token = context.get("token");
        Response response = client.deleteBooking(bookingId, token);
        context.set("response", response);
    }
}
