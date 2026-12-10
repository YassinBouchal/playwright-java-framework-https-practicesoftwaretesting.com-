package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import context.TestContext;
import io.cucumber.java.en.Then;
import pages.base.BasePage;

public class ProductPage extends BasePage {
    public ProductPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Locator productName() {
        return byDataTest("product-name");
    }

    public Locator unitPrice() {
        return byDataTest("unit-price");
    }

    public Locator description() {
        return byDataTest("product-description");
    }

    public Locator addToCartButton() {
        return byDataTest("add-to-cart");
    }

    public Locator successToast(String message) {
        return getBrowserManager().getPage().getByLabel(message);
    }

    public Locator quantityField() {
        return byDataTest("quantity");
    }

    public Locator cartQuantity() {
        return byDataTest("cart-quantity");
    }

    public void goToCart() {
        byDataTest("nav-cart").click();
        getBrowserManager().getPage().waitForURL("**/checkout");
    }

    public void clickAddToCartButton() {
        getBrowserManager().getPage().waitForResponse(
                response -> response.url().contains("/carts/") && response.status() == 200,
                // Triggers the response
                () -> byDataTest("add-to-cart").click()
        );
    }

    public void fillQuantity(int quantity) {
        quantityField().fill(Integer.toString(quantity));
    }


}
