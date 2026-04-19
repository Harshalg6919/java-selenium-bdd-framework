package com.harshalg.automation.api.clients;

import com.harshalg.automation.api.models.AuthRequest;
import com.harshalg.automation.api.models.Booking;
import com.harshalg.automation.config.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * REST Assured client for the Restful-Booker API.
 * Each public method maps to a single endpoint and returns the raw Response
 * so step definitions can assert on status, headers, and body as needed.
 */
public class BookingClient {

    private final String baseUrl = ConfigReader.apiBaseUrl();

    private RequestSpecification baseRequest() {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public Response authenticate(String username, String password) {
        AuthRequest req = new AuthRequest(username, password);
        return baseRequest()
                .body(req)
                .when()
                .post("/auth");
    }

    public Response authenticate() {
        return authenticate(ConfigReader.apiUsername(), ConfigReader.apiPassword());
    }

    public Response createBooking(Booking booking) {
        return baseRequest()
                .body(booking)
                .when()
                .post("/booking");
    }

    public Response getBookingById(int id) {
        return baseRequest()
                .when()
                .get("/booking/" + id);
    }

    public Response updateBooking(int id, Booking booking, String token) {
        return baseRequest()
                .header("Cookie", "token=" + token)
                .body(booking)
                .when()
                .put("/booking/" + id);
    }

    public Response deleteBooking(int id, String token) {
        return baseRequest()
                .header("Cookie", "token=" + token)
                .when()
                .delete("/booking/" + id);
    }
}
