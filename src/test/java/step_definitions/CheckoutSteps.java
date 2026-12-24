package step_definitions;

import api.models.CustomerAddress;
import context.TestContext;
import context.UserContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutSteps {
    private final CheckoutPage checkoutPage;
    private final UserContext userContext;
    private final TestContext testContext;

    public CheckoutSteps(CheckoutPage checkoutPage, UserContext userContext, TestContext testContext) {
        this.checkoutPage = checkoutPage;
        this.userContext = userContext;
        this.testContext = testContext;
    }

    @Given("I am on the shopping cart page")
    public void i_am_on_the_shopping_cart_page() {
        checkoutPage.goToCartPage();}

    @When("I complete the checkout steps with payment {string}")
    public void i_complete_the_checkout_steps_with_payment(String paymentMethod) {
        // Cart → Billing Address
        checkoutPage.proceedUntilBillingAddress();
        assertThat(checkoutPage.currentStep()).containsText("Billing Address");

        // Billing Address → Payment
        checkoutPage.proceedToPayment();
        assertThat(checkoutPage.currentStep()).containsText("Payment");

        // Selection of payment method
        checkoutPage.selectPaymentMethod(paymentMethod);
        assertThat(checkoutPage.confirmButton()).isEnabled();

        // Confirm payment
        checkoutPage.confirm();
    }

    @Then("I should see the success payment message {string}")
    public void i_should_see_the_success_payment_message(String message) {
        assertThat(checkoutPage.successPaymentMessage()).hasText(message);
    }

    @When("I reach the billing address step")
    public void i_reach_the_billing_address_step() {
        // Cart → Billing Address
        checkoutPage.proceedUntilBillingAddress();
        assertThat(checkoutPage.currentStep()).containsText("Billing Address");
    }

    @Then("I should see the account address as the billing address")
    public void i_should_see_the_account_address_as_the_billing_address() {
        CustomerAddress customerAddress = userContext.get("address");

        // Assertions
        assertThat(checkoutPage.billingCountry()).hasValue(customerAddress.country());
        assertThat(checkoutPage.billingPostalCode()).hasValue(customerAddress.postalCode());
        assertThat(checkoutPage.billingHouseNumber()).hasValue(customerAddress.houseNumber());
        assertThat(checkoutPage.billingStreet()).hasValue(customerAddress.street());
        assertThat(checkoutPage.billingCity()).hasValue(customerAddress.city());
        assertThat(checkoutPage.billingState()).hasValue(customerAddress.state());
    }

    @And("I confirm the order")
    public void i_confirm_the_order() {
        assertThat(checkoutPage.successPaymentMessage()).isVisible();
        checkoutPage.completeCheckout();

        // Save invoice number to TestContext
        assertThat(checkoutPage.orderConfirmationMessage()).isVisible();
        testContext.setInvoiceNumber(checkoutPage.getInvoiceNumber());
    }

}
