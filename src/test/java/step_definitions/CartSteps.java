package step_definitions;

import context.TestContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.CartPage;
import pages.ProductPage;
import utils.ListUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartSteps {
    private final CartPage cartPage;
    private final TestContext ctx;

    public CartSteps(CartPage cartPage, TestContext ctx) {
        this.cartPage = cartPage;
        this.ctx = ctx;
    }

    @Then("the cart should contain {string} with quantity {int}")
    public void the_cart_should_contain_with_quantity(String productName, Integer quantity) {
        assertThat(cartPage.productTitle()).hasText(productName);
        // Using hasValue() because the quantity is stored in an input value (not inner text)
        assertThat(cartPage.productQuantity()).hasValue(Integer.toString(quantity));
    }
    @And("the cart total should be the unit price multiplied by {int}")
    public void the_cart_total_should_be_the_unit_price_multiplied_by(Integer quantity) {
        BigDecimal price  = ListUtils.parseBigDecimal(ctx.getListedPrice());
        BigDecimal actual = ListUtils.parseBigDecimal(cartPage.cartTotal().innerText());
        BigDecimal expected = price.multiply(BigDecimal.valueOf(quantity))
                .setScale(2, RoundingMode.HALF_UP);

        Assert.assertEquals(actual.compareTo(expected), 0,
                "Cart total mismatch: actual " + actual + " vs expected " + expected);

        // Assert the total price is equal to price x quantity
        Assert.assertEquals(
                actual.compareTo(expected), 0, "Cart total mismatch: " + actual + " vs " + expected);
    }
}
