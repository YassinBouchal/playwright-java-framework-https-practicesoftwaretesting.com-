package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import pages.base.BasePage;

import java.util.regex.Pattern;

public class LoginPage extends BasePage {

    public LoginPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Page login(String email, String password) {
        fillFieldByLabel("Email address *", email);
        fillFieldByLabel("Password *", password);
        Locator loginButton = getBrowserManager().getPage().getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        loginButton.click();

        return getBrowserManager().getPage();
    }

    public void goToHomePage() {
        getBrowserManager().getPage().waitForURL("**/account");
        byDataTest("nav-home").click();
    }

    public Locator loginError() {
        return getBrowserManager().getPage().locator("[data-test$=\"-error\"]");
    }

    public Locator loginTitle() {
        return getBrowserManager().getPage().getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Login"));
    }
}
