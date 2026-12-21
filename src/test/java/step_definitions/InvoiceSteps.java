package step_definitions;

import com.microsoft.playwright.Locator;
import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.InvoicePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InvoiceSteps {
    private final InvoicePage invoicePage;
    private final TestContext testContext;

    public InvoiceSteps(InvoicePage invoicePage, TestContext testContext) {
        this.invoicePage = invoicePage;
        this.testContext = testContext;
    }

    @When("I go to My invoices page")
    public void i_go_to_my_invoices_page() {
        invoicePage.goToInvoicesPage();
        assertThat(invoicePage.pageTitle()).hasText("Invoices");
    }

    @Then("I should see the invoice number of my order in the list")
    public void i_should_see_the_invoice_number_of_my_order_in_the_list() {
        String invoiceNumber = testContext.getInvoiceNumber();

        Assert.assertTrue(
                invoiceNumber != null && !invoiceNumber.isBlank(),
                "Invoice number was not captured: " + invoiceNumber);
        Locator invoiceRow = invoicePage.invoiceNumberRow().filter(new Locator.FilterOptions().setHasText(invoiceNumber));

        assertThat(invoiceRow).isVisible();
    }


}
