@regression @contact
Feature: Practicesoftwaretesting.com - Contact Form

  Background:
    Given I am on the home page
    And I go to Contact page


  @TOOL-109
  Scenario: Send a valid contact message
    When I send a contact message with
      | firstName | Jane                                                   |
      | lastName  | Doe                                                    |
      | email     | jane.doe@example.com                                   |
      | subject   | Customer service                                       |
      | message   | I have a big problem which needs immediate resolution! |
    Then I should see the confirmation message "Thanks for your message! We will contact you shortly."


  @TOOL-109
  Scenario Outline: Contact form validation
    When I send a contact message with
      | firstName | <firstName> |
      | lastName  | <lastName>  |
      | email     | <email>     |
      | subject   | <subject>   |
      | message   | <message>   |
    Then I should see the validation message "<validationMessage>" for the "<field>" field

    Examples: Missing required field
      | field     | firstName | lastName | email                | subject          | message                                        | validationMessage      |
      | firstName |           | Doe      | jane.doe@example.com | Customer service | A message long enough to pass the minimum rule | First name is required |
      | lastName  | Joe       |          | joe.doe@example.com  | Customer service | A message long enough to pass the minimum rule | Last name is required  |
      | email     | Joe       | Boer     |                      | Customer service | A message long enough to pass the minimum rule | Email is required      |
      | subject   | Jane      | Doe      | email@examples.com   |                  | A message not long enough to pass the min rule | Subject is required    |
      | message   | Jane      | Doe      | email@examples.com   | Customer service |                                                | Message is required    |

    Examples: Invalid values
      | field   | firstName | lastName | email              | subject          | message                                        | validationMessage                     |
      | email   | Jane      | Doe      | not-an-email       | Customer service | A message not long enough to pass the min rule | Email format is invalid               |
      | message | Jane      | Doe      | email@examples.com | Customer service | A message not long enough                      | Message must be minimal 50 characters |
