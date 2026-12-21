package step_definitions;

import com.microsoft.playwright.Locator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ContactPage;
import utils.ListUtils;

import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ContactSteps {
    private final ContactPage contactPage;

    public ContactSteps(ContactPage contactPage) {
        this.contactPage = contactPage;
    }

    @When("I send a contact message with")
    public void i_send_a_contact_message_with(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap();
        String firstName = ListUtils.value(data, "firstName");
        String lastName = ListUtils.value(data, "lastName");
        String email = ListUtils.value(data, "email");
        String subject = ListUtils.value(data, "subject");
        String message = ListUtils.value(data, "message");
        contactPage.fillInFirstNameAndLastName(firstName, lastName);
        contactPage.fillInEmailAddress(email);
        contactPage.selectSubject(subject);
        contactPage.fillInMessage(message);
        contactPage.clickSendButton();
    }

    @Then("I should see the confirmation message {string}")
    public void i_should_see_the_confirmation_message(String confirmationMessage) {
        assertThat(contactPage.successContactMessage()).hasText(confirmationMessage);
    }

    @Then("I should see the validation message {string} for the {string} field")
    public void i_should_see_the_validation_message_for_the_field(String validationMessage, String field) {
        Locator validationSuccess = contactPage.successContactMessage();

        Locator targetElement = contactPage.errorMessageFor(field);
        assertThat(targetElement).hasText(validationMessage);
        assertThat(validationSuccess).isHidden();
    }
}
