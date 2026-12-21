@regression @checkout
  # @authenticated (see Hooks.login):
#   - creates a new customer through the API (unique email, fixed country/postal code)
#   - logs in through the UI and lands on the home page
# Each scenario gets its own user, so scenarios can run in parallel.

#User story
#En tant que client, je veux finaliser ma commande et payer afin de recevoir mes outils.
#Critères d'acceptation
#• AC1 : depuis le panier, je passe les étapes Cart → Sign in → Billing Address → Payment.
#• AC2 : l'adresse de facturation est pré-remplie avec celle de mon compte.
#• AC3 : avec le paiement « Cash on Delivery », la confirmation « Payment was successful » s'affiche.
#• AC4 : après confirmation, la commande apparaît dans « My invoices ».

Feature: Practicesoftwaretesting.com - Complete checkout and order

  Background:
    Given I am on the product page of "Combination Pliers"
    And I add 1 unit of the product to the cart

  @TOOL-111 @authenticated
  Scenario: Complete the checkout steps
    Given I am on the shopping cart page
    When I complete the checkout steps with payment "Cash on Delivery"
    Then I should see the success payment message "Payment was successful"

  @TOOL-111 @authenticated
  Scenario: The billing address is pre-filled based on the account information
    Given I am on the shopping cart page
    When I reach the billing address step
    Then I should see the account address as the billing address


    #Todo later: make an order through API for faster execution
  @TOOL-111 @authenticated
  Scenario:  The order you just placed is available on the “My Invoices” page
    Given I am on the shopping cart page
    And I complete the checkout steps with payment "Cash on Delivery"
    And I confirm the order
    When I go to My invoices page
    Then I should see the invoice number of my order in the list