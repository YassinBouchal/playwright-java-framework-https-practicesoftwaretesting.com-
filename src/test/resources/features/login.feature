@regression @login
Feature: Practicesoftwaretesting.com - Login with valid and invalid credentials

  Background:
    Given I am on the home page

  @TOOL-103
  Scenario Outline: Login with valid email and password
    When I go to Sign in page
    And I log in with the email '<email>' and the password '<password>'
    Then I should be logged in with '<username>'

    Examples:
      | email                                 | password  | username  |
      | admin@practicesoftwaretesting.com     | welcome01 | John Doe  |
      | customer@practicesoftwaretesting.com  | welcome01 | Jane Doe  |
      | customer2@practicesoftwaretesting.com | welcome01 | Jack Howe |
      | customer3@practicesoftwaretesting.com | pass123   | Bob Smith |

  @TOOL-104
  Scenario Outline: Login with invalid credentials
    When I go to Sign in page
    And I log in with the email '<email>' and the password '<password>'
    Then I should see the error message '<message>'

    Examples:
      | email              | password | message                   |
      | example@google.com | 12345789 | Invalid email or password |
      | examplegoogle.com  | 12345789 | Email format is invalid   |
      |                    | 12345789 | Email is required         |
      | example@google.com |          | Password is required      |

