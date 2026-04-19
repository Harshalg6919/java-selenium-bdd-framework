@api
Feature: Authentication (API)
  As an API consumer
  I want to obtain an auth token
  So that I can call protected endpoints

  @smoke @positive
  Scenario: Valid credentials return an auth token
    When I request an auth token with valid credentials
    Then the response status code should be 200
    And the response should contain a non-empty token

  @negative
  Scenario: Invalid credentials do not return a token
    When I request an auth token with username "wrong" and password "wrong"
    Then the response should not contain a token
