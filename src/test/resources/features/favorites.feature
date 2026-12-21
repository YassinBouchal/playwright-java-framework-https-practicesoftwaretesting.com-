@regression
Feature: Practicesoftwaretesting.com - End to end test to manage favorites

  Background:
    Given I am on the home page

  @TOOL-110 @authenticated @favorites
  Scenario: Add product to favorites
    Given I open the product sheet "Combination Pliers"
    When I add the product to my favorites
    Then the product should be displayed in the favorites page

  @TOOL-110 @authenticated @favorites
  Scenario: Remove a product from favorites
    Given I open the product sheet "Combination Pliers"
    And I add the product to my favorites
    And I navigate to My favorites page
    And the product added "Combination Pliers" is present
    When I remove "Combination Pliers" from my favorites
    Then "Combination Pliers" should no longer be displayed in my favorites

  @TOOL-110
  Scenario: Add a product without being logged in
    Given I open the product sheet "Combination Pliers"
    When I try to add the product to my favorites
    Then I should see the unauthorized error message "Unauthorized, can not add product to your favorite list."