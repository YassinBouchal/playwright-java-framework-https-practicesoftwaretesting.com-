package step_definitions;

import com.microsoft.playwright.Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.LoginPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginSteps {
    private final LoginPage loginPage;

    public LoginSteps(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    @And("I log in with the email {string} and the password {string}")
    public void i_log_in_with_the_email_and_the_password(String email, String password) {
        Page page = loginPage.login(email, password);
        assertThat(page).hasURL(Pattern.compile(".*(/account|/admin/dashboard|/auth/login)$"));

    }

    @Then("I should be logged in with {string}")
    public void i_should_be_logged_in_with(String username) {
        assertThat(loginPage.loggedInWith()).hasText(username);
    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String message) {
        assertThat(loginPage.loginError()).isVisible();
        assertThat(loginPage.loginError()).hasText(message);
    }

}
