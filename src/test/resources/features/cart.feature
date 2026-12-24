@regression @cart

Feature: Practicesoftwaretesting.com - Add products to shopping cart

  Background:
    Given I am on the home page
    And I am on the product page of "Bolt Cutters"

  @TOOL-108
  Scenario Outline: Add a product to the cart
    When I add <quantity> unit of the product to the cart
    Then I should see the confirmation "Product added to shopping cart."
    And the cart badge should show <quantity>

    Examples:
      | quantity |
      | 1        |
      | 4        |

  @TOOL-108
  Scenario Outline: The cart shows the right quantity and total
    Given I add <quantity> units of the product to the cart
    When I open the shopping cart
    Then the cart should contain "Bolt Cutters" with quantity <quantity>
    And the cart total should be the unit price multiplied by <quantity>

    Examples:
      | quantity |
      | 1        |
      | 7        |
      | 10        |