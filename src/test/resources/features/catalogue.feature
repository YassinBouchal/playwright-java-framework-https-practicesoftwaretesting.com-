@regression @catalogue
Feature: Practicesoftwaretesting.com - Filter and sort functionality

  Background:
    Given I am on the home page

  @TOOL-106
  Scenario Outline: Filtering by one category shows only that category's products
    When I check the "<category>" category
    Then I should only see products from this list: "<products>"

    Examples:
      | category | products                                                                                                                                |
      | Pliers   | Combination Pliers, Pliers, Bolt Cutters, Long Nose Pliers, Slip Joint Pliers                                                           |
      | Hammer   | Claw Hammer with Shock Reduction Grip, Hammer, Claw Hammer, Thor Hammer, Sledgehammer, Claw Hammer with Fiberglass Handle, Court Hammer |

  @TOOL-106
  Scenario: Filter by categories
    When I filter by the categories
      | Hammer |
      | Pliers |
    Then every product should belong to one of these categories

  @TOOL-106
  Scenario: Remove a category filter
    Given I check the "Hammer" category
    When I remove the category filter "Hammer"
    Then I should see products outside the "Hammer" category again


  @TOOL-107
  Scenario Outline: Sorting products in '<order>' order
    When I sort the products in '<value>'
    Then I should see the products correctly sorted in '<order>'

    Examples:
      | value      | order              |
      | price,asc  | Price (Low - High) |
      | price,desc | Price (High - Low) |
      | name,asc   | Name (A - Z)       |
      | name,desc  | Name (Z - A)       |
