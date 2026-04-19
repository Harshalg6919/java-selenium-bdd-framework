@ui
Feature: Shopping cart (UI)
  As a logged-in customer
  I want to add items to my cart

  Background:
    Given I am logged in as "standard_user"

  @smoke
  Scenario: Add a single item to the cart
    When I add "Sauce Labs Backpack" to the cart
    Then the cart badge should show "1"

  Scenario: Add multiple items to the cart
    When I add the following items to the cart:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    Then the cart badge should show "3"

  Scenario: Remove an item from the cart
    Given I have added "Sauce Labs Backpack" to the cart
    When I remove "Sauce Labs Backpack" from the cart
    Then the cart badge should not be visible
