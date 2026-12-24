package pages.base;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class BasePage {
    private final BrowserManager browserManager;

    public BasePage(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    public void navigate(String url) {
        browserManager.getPage().navigate(url);
    }

    //In Java, "protected" means that the member can be accessed by classes in the same package or subclasses.
    protected BrowserManager getBrowserManager() {
        return browserManager;
    }

    public void waitAndClickByRole(String role, String name) {
        Locator element = browserManager.getPage().getByRole(AriaRole.valueOf(role.toUpperCase()), new Page.GetByRoleOptions().setName(name));
        element.click();
    }

    public void waitAndClickBySelector(String selector) {
        browserManager.getPage().waitForSelector(selector, new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));
        browserManager.getPage().click(selector);
    }

    public void waitAndClick(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        locator.click();
    }

    public void fillFieldByPlaceholder(String placeholder, String value) {
        getBrowserManager().getPage().getByPlaceholder(placeholder).fill(value);
    }

    public void fillFieldByLabel(String label, String value) {
        getBrowserManager().getPage().getByLabel(label).fill(value);
    }

    public void pause() {
        getBrowserManager().getPage().pause();
    }

    protected Locator byDataTest(String id) {
        return getBrowserManager().getPage().locator("[data-test='" + id + "']");
    }

    protected Locator byText(String text) {
        return getBrowserManager().getPage().getByText(text);
    }

    public void goToSignInPage() {
        byDataTest("nav-sign-in").click();
        getBrowserManager().getPage().waitForURL("**/auth/login");
    }

    public void goToRegistrationPage() {
        navigate("https://practicesoftwaretesting.com/auth/register");
        getBrowserManager().getPage().waitForURL("**/auth/register");
    }

    public void goToCartPage() {
        byDataTest("nav-cart").click();
        getBrowserManager().getPage().waitForURL("**/checkout");
    }

    public void goToInvoicesPage() {
        navigate("https://practicesoftwaretesting.com/account/invoices");
        getBrowserManager().getPage().waitForURL("**/account/invoices");
    }

    public Locator pageTitle() {
        return byDataTest("page-title");
    }
}
