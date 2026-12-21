package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import pages.base.BasePage;

public class CheckoutPage extends BasePage {


    public CheckoutPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Locator currentStep() {
        return getBrowserManager().getPage().locator(".current");
    }

    // From Cart > Sign In > Billing Address
    public void proceedUntilBillingAddress() {
        byDataTest("proceed-1").click();
        currentStep().filter(new Locator.FilterOptions().setHasText("Sign in")).waitFor();
        byDataTest("proceed-2").click();
    }

    // From Billing Address to Payment
    public void proceedToPayment() {
        byDataTest("proceed-3").click();
    }

    public void selectPaymentMethod(String paymentMethod) {
        byDataTest("payment-method").selectOption(paymentMethod);
    }


    public Locator confirmButton() {
        return byDataTest("finish");
    }

    public void confirm() {
        confirmButton().click();
    }

    public void completeCheckout() {
        confirm();
    }

    public Locator successPaymentMessage() {
        return byDataTest("payment-success-message");
    }

    public Locator billingCountry() {
        return byDataTest("country");
    }

    public Locator billingPostalCode() {
        return byDataTest("postal_code");
    }

    public Locator billingHouseNumber() {
        return byDataTest("house_number");
    }

    public Locator billingStreet() {
        return byDataTest("street");
    }

    public Locator billingCity() {
        return byDataTest("city");
    }

    public Locator billingState() {
        return byDataTest("state");
    }

    public String getInvoiceNumber() {
        return getBrowserManager().getPage().locator("#order-confirmation span").innerText();
    }

    public Locator orderConfirmationMessage() {
        return getBrowserManager().getPage().locator("#order-confirmation");
    }

}
