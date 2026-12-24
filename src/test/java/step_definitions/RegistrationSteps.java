package step_definitions;

import api.clients.UserApiClient;
import api.models.Customer;
import api.models.CustomerAddress;
import com.microsoft.playwright.Locator;
import context.UserContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import pages.RegistrationPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class RegistrationSteps {
    private final RegistrationPage registrationPage;
    private final UserContext userContext;
    private final Faker faker = new Faker();
    private final String STREET = "Remylaan";
    private final String CITY = "Herve";
    private final String STATE = "Luxemburg";
    private final String COUNTRY_CODE = "BE";
    private final String POSTAL_CODE = "1000";

    public RegistrationSteps(RegistrationPage registrationPage, UserContext userContext) {
        this.registrationPage = registrationPage;
        this.userContext = userContext;

    }

    @Given("I am on the Registration page")
    public void i_am_on_the_registration_page() {
        registrationPage.goToRegistrationPage();
        assertThat(registrationPage.customerRegistrationTitle()).isVisible();
    }

    @When("I register with valid information")
    public void i_register_with_valid_information() {
        UserApiClient userApiClient = new UserApiClient();
        Customer newCustomer = userApiClient.generateCustomer();
        registrationPage.fillRegistrationForm(newCustomer);
        userContext.set("customer", newCustomer);
        registrationPage.clickRegister();
    }

    @Given("a customer is already registered")
    public void a_customer_is_already_registered() {
        // Register client via API
        UserApiClient userApiClient = new UserApiClient();
        userApiClient.registerClient(userContext);
    }

    @When("I register with an existing email address")
    public void i_register_with_an_existing_email_address() {
        Customer existingCustomer = userContext.get("customer");
        registrationPage.fillRegistrationForm(existingCustomer);
        registrationPage.clickRegister();
    }

    @Then("I should see an error message {string}")
    public void i_should_see_an_error_message(String errorMessage) {
        Locator error = registrationPage.registerError();
        assertThat(error).hasText(errorMessage);
    }

    @Given("all registration fields are filled in except the password")
    public void all_registration_fields_are_filled_in_except_the_password() {
        Customer newCustomer = new UserApiClient().generateCustomer();
        userContext.set("customer", newCustomer);
    }

    @When("I try to register with the password {string}")
    public void i_try_to_register_with_the_password(String password) {
        Customer customer = userContext.get("customer");
        Customer copy = customer.withPassword(password);
        registrationPage.fillRegistrationForm(copy);
        registrationPage.clickRegister();
    }

    @Then("I should see an error message on the password field")
    public void i_should_see_an_error_message_on_the_password_field() {
        assertThat(registrationPage.passwordError()).isVisible();
    }

    @And("the criterion {string} should be marked as not satisfied")
    public void the_criterion_should_be_marked_as_not_satisfied(String criterion) {
        Locator passwordCriterion = registrationPage.passwordCriterion().filter(new Locator.FilterOptions().setHasText(criterion));
        assertThat(passwordCriterion).isVisible();
        assertThat(passwordCriterion).not().hasClass(Pattern.compile("text-success"));
    }

    @Given("all registration fields are filled in except {string}")
    public void all_registration_fields_are_filled_in_except(String field) {
        Customer newCustomer = new UserApiClient().generateCustomer();
        userContext.set("customer", newCustomer);
//        registrationPage.fillRegistrationForm(newCustomer);
        // Target the specified field and set an empty value
        Customer customer = newCustomer.withEmptyField(field);
        registrationPage.fillRegistrationForm(customer);
    }
    @When("I try to register")
    public void i_try_to_register() {
        registrationPage.clickRegister();
    }
    @Then("I should see the error {string} on the {string} field")
    public void i_should_see_the_error_on_the_field(String errorMessage, String field) {
        Locator errorField = registrationPage.errorField(field);
        assertThat(errorField).containsText(errorMessage);
    }

    @And("I should stay in the Registration page")
    public void i_should_stay_in_the_registration_page() {
        assertThat(registrationPage.customerRegistrationTitle()).isVisible();
    }

}
