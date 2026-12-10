@regression @search
Feature: Practicesoftwaretesting.com - Product Search

  Background:
    Given I am on the home page

  @TOOL-101
  Scenario Outline: Search existing product
    When I search for '<keyword>'
    And I click on the search button
    Then I should see products containing '<keyword>'

    Examples:
      | keyword |
      | Hammer  |
      | Pliers  |
      | hammer  |

  @TOOL-102
  Scenario: Viewing a product sheet
    When I open the product sheet "Combination Pliers"
    Then I should see the product name, price, description and button Add to cart
    And The name and price should match the catalogue


  @TOOL-105
  #AC1: a keyword with no matching displays the message "There are no products found."
  #AC2: no product card is displayed
  Scenario Outline: Search non-existing product
    When I search for '<keyword>'
    And I click on the search button
    Then I should see the message '<message>'

    Examples:
      | keyword    | message                      |
      | Lightsaber | There are no products found. |
      | xyz123     | There are no products found. |






