package step_definitions;

import api.models.Customer;
import com.microsoft.playwright.Page;
import context.UserContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.LoginPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginSteps {
    private static final Logger log = LoggerFactory.getLogger(LoginSteps.class);
    private final LoginPage loginPage;
    private final UserContext userContext;

    public LoginSteps(LoginPage loginPage, UserContext userContext) {
        this.loginPage = loginPage;
        this.userContext = userContext;
    }

    @And("I log in with the email {string} and the password {string}")
    public void i_log_in_with_the_email_and_the_password(String email, String password) {
        Page page = loginPage.login(email, password);
        assertThat(page).hasURL(Pattern.compile(".*(/account|/admin/dashboard|/auth/login)$"));

    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String message) {
        assertThat(loginPage.loginError()).isVisible();
        assertThat(loginPage.loginError()).hasText(message);
    }

    @Then("I should be redirected to the login page")
    public void i_should_be_redirected_to_the_login_page() {
        assertThat(loginPage.loginTitle()).isVisible();
    }

    @When("I log in with my new credentials")
    public void i_log_in_with_my_new_credentials() {
        Customer customer = userContext.get("customer");
        String email = customer.email();
        String password = customer.password();
        loginPage.login(email, password);
    }

}
