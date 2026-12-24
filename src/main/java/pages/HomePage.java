package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import pages.base.BasePage;

import java.util.List;

public class HomePage extends BasePage {

    public HomePage(BrowserManager browserManager) {
        super(browserManager);
    }

    public void navigateToHomePage() {
        navigate("https://practicesoftwaretesting.com/");
    }

    public void clickSignInButton() {
        byDataTest("nav-sign-in").click();
    }

    public void clickContactButton() {
        byDataTest("nav-contact").click();
    }

    public void searchProduct(String productName) {
        getBrowserManager().getPage().getByLabel("Search").fill(productName);
    }

    public void clickSearchButton() {
        // Waits for the next response matching some conditions
        getBrowserManager().getPage().waitForResponse(
                response -> response.url().contains("/products/search") && response.status() == 200,
                            // Triggers the response
                            () -> getBrowserManager().getPage().locator("[data-test=\"search-submit\"]").click()

        );
    }
    public Locator loggedInWith() {
        return getBrowserManager().getPage().locator("[data-test=\"nav-menu\"]");
    }

    public Locator searchCaption() {
        return getBrowserManager().getPage().locator("[data-test=\"search-caption\"]");
    }

    public Locator searchTerm() {
        return getBrowserManager().getPage().locator("[data-test=\"search-term\"]");
    }

    public Locator products() {
        return getBrowserManager().getPage().locator(".card");
    }

    public Locator productTitles() {
        return getBrowserManager().getPage().locator("[data-test=\"product-name\"]");
    }

    public Locator productPrices() {
        return getBrowserManager().getPage().locator("[data-test=\"product-price\"]");
    }

    public ProductPage openProduct(String productName) {
        Locator product = getBrowserManager().getPage().locator("[data-test=\"product-name\"]").filter(
                new Locator.FilterOptions().setHasText(productName));
        product.click();
        getBrowserManager().getPage().waitForURL("**/product/**");

        return new ProductPage(getBrowserManager());
    }

    public Locator searchResultCount() {
        return getBrowserManager().getPage().getByTestId("search-result-count");
    }

    public Locator noResults() {
        return getBrowserManager().getPage().locator("[data-test=\"no-results\"]");
    }

    public int getSearchResultCount() {
        Locator element = getBrowserManager().getPage().getByTestId("search-result-count");
        element.waitFor();

        String searchCount = element.innerText().split(" ")[0];
        return Integer.parseInt(searchCount);
    }

    public void checkCategory(String category) {
        getBrowserManager().getPage().waitForResponse(
                response -> response.url().contains("/products")
                        && response.request().method().equals("QUERY")
                        && response.status() == 200,
                // Triggers the response
                () -> getBrowserManager().getPage()
                        .getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(category)).check()
        );
    }
    // refactor the waitForResponse because it is called twice in this class
    public void uncheckCategory(String category) {
        getBrowserManager().getPage().waitForResponse(
                response -> response.url().contains("/products")
                        && response.request().method().equals("QUERY")
                        && response.status() == 200,
                // Triggers the response
                () -> getBrowserManager().getPage()
                        .getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(category)).uncheck()
        );
    }

    public void sortProducts(String sortOption) {
        Locator select = getBrowserManager().getPage().locator("[data-test=\"sort\"]");

        getBrowserManager().getPage().waitForResponse(
                response -> response.url().contains("/products")
                        && response.request().method().equals("QUERY")
                        && response.status() == 200,
                // Triggers the response
                () -> select.selectOption(sortOption)
        );
    }

}
