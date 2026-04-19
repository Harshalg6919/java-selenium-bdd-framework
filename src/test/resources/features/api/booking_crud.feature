@api
Feature: Booking CRUD operations (API)
  As an API consumer
  I want to create, read, update, and delete bookings

  Background:
    Given I have a valid auth token

  @smoke @positive
  Scenario: Create a new booking
    When I create a booking with:
      | firstname | Harshal   |
      | lastname  | Gangurde  |
      | totalprice| 150       |
      | depositpaid | true    |
      | additionalneeds | Breakfast |
    Then the response status code should be 200
    And the response body should contain the created booking details

  @smoke
  Scenario: Retrieve a booking by ID
    Given I have created a booking
    When I retrieve the booking by its ID
    Then the response status code should be 200
    And the retrieved booking should match the created booking

  @regression
  Scenario: Update a booking
    Given I have created a booking
    When I update the booking's first name to "Updated"
    Then the response status code should be 200
    And the booking's first name should be "Updated"

  @regression
  Scenario: Delete a booking
    Given I have created a booking
    When I delete the booking
    Then the response status code should be 201
