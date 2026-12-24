package pages;

import api.models.Customer;
import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import context.UserContext;
import org.testng.util.Strings;
import pages.base.BasePage;

import java.util.concurrent.atomic.AtomicInteger;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class RegistrationPage extends BasePage {

    public RegistrationPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Locator customerRegistrationTitle() {
        return getBrowserManager().getPage()
                .getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Customer registration"));
    }

    private static final int EXPECTED_LOOKUPS = 2; // the app sends the same postcode-lookup twice

    public void fillRegistrationForm(Customer customer) {
        Page page = getBrowserManager().getPage();
        // debug
        // Count the postcode-lookup responses received during this fill
        AtomicInteger lookupCount = new AtomicInteger();
        page.onResponse(r -> {
            if (r.url().contains("/postcode-lookup")) {
                lookupCount.incrementAndGet();
            }
        });

        firstName().fill(customer.firstName());
        lastName().fill(customer.lastName());
        dateOfBirth().fill(customer.dateOfBirth());
        country().selectOption(customer.address().country());
        postalCode().fill(customer.address().postalCode());

        boolean lookupExpected =
                !Strings.isNullOrEmpty(customer.address().country())
                        && !Strings.isNullOrEmpty(customer.address().postalCode())
                        && !Strings.isNullOrEmpty(customer.address().houseNumber());

        if (lookupExpected) {
            page.waitForResponse(
                    response -> response.url().contains("/postcode-lookup") && response.status() == 200,
                    // Triggers the lookup
                    () -> houseNumber().fill(customer.address().houseNumber())
            );
            // The app sends the same lookup twice: wait for both before touching street/city/state
            page.waitForCondition(
                    () -> lookupCount.get() >= EXPECTED_LOOKUPS,
                    new Page.WaitForConditionOptions().setTimeout(5000)
            );
            assertThat(street()).not().isEmpty();
        } else {
            houseNumber().fill(customer.address().houseNumber());
        }

        street().fill(customer.address().street());
        city().fill(customer.address().city());
        state().fill(customer.address().state());
        phone().fill(customer.phone());
        email().fill(customer.email());
        password().fill(customer.password());
    }

    public Locator firstName() {
        return byDataTest("first-name");
    }

    public Locator lastName() {
        return byDataTest("last-name");
    }

    public Locator dateOfBirth() {
        return byDataTest("dob");
    }

    public Locator country() {
        return byDataTest("country");
    }

    public Locator postalCode() {
        return byDataTest("postal_code");
    }

    public Locator houseNumber() {
        return byDataTest("house_number");
    }

    public Locator street() {
        return byDataTest("street");
    }

    public Locator city() {
        return byDataTest("city");
    }

    public Locator state() {
        return byDataTest("state");
    }

    public Locator phone() {
        return byDataTest("phone");
    }

    public Locator email() {
        return byDataTest("email");
    }

    public Locator password() {
        return byDataTest("password");
    }

    public Locator registerButton() {
        return byDataTest("register-submit");
    }

    public void clickRegister() {
        registerButton().click();
    }

    public Locator registerError() {
        return byDataTest("register-error");
    }

    public Locator passwordError() {
        return byDataTest("password-error");
    }

    public Locator passwordCriterion() {
        return getBrowserManager().getPage().locator("#passwordHelp li");
    }

    public Locator errorField(String field) {
        return byDataTest(field + "-error");
    }
}
