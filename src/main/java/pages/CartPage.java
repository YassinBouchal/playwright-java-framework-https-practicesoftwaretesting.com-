package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import context.TestContext;
import pages.base.BasePage;

public class CartPage extends BasePage {

    public CartPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Locator productTitle() {
        return byDataTest("product-title");
    }

    public Locator productQuantity() {
        return byDataTest("product-quantity");
    }

    public Locator cartTotal() {
        return byDataTest("cart-total");
    }

    public Locator productPrice() {
        return byDataTest("product-price");
    }

    public Double calculateTotalPrice(int quantity,  double unitPrice) {
        return quantity * unitPrice;
    }
}
