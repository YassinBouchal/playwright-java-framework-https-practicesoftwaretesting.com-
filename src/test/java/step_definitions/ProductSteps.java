package step_definitions;

import context.TestContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ProductPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductSteps {
    private final ProductPage productPage;
    private final TestContext testContext;

    public ProductSteps(ProductPage productPage, TestContext testContext) {
        this.productPage = productPage;
        this.testContext = testContext;
    }

    @Then("I should see the product name, price, description and button Add to cart")
    public void i_should_see_the_product_name_price_description_and_button_add_to_cart() {
        assertThat(productPage.productName()).isVisible();
        assertThat(productPage.unitPrice()).isVisible();
        assertThat(productPage.description()).isVisible();
        assertThat(productPage.addToCartButton()).isEnabled();
    }

    @And("The name and price should match the catalogue")
    public void the_name_and_price_should_match_the_catalogue() {
        assertThat(productPage.productName()).hasText(testContext.getListedName());
        assertThat(productPage.unitPrice()).hasText(testContext.getListedPrice().replace("$", ""));
    }

    @When("I add {int} unit(s) of the product to the cart")
    public void i_add_units_of_the_product_to_the_cart(int quantity) {
        assertThat(productPage.addToCartButton()).isVisible();

        // Fill in quantity
        productPage.fillQuantity(quantity);

        // Add the product to cart
        productPage.clickAddToCartButton();

        // Set product price in testcontext
        testContext.setListedPrice(productPage.unitPrice().innerText());
    }

    @Then("I should see the confirmation {string}")
    public void i_should_see_the_confirmation(String message) {
        // Verify the success toast is displayed after adding product to cart
        assertThat(productPage.successToast(message)).isVisible();
    }

    @Then("the cart badge should show {int}")
    public void the_cart_badge_should_show(Integer quantity) {
        // Verify cart quantity badge equals the quantity added
        assertThat(productPage.cartQuantity()).hasText(Integer.toString(quantity));
    }

    @When("I open the shopping cart")
    public void i_open_the_shopping_cart() {
        // Navigate to the shopping cart
        productPage.goToCartPage();
    }

    @And("I add the product to my favorites")
    public void i_add_the_product_to_my_favorites() {
        assertThat(productPage.productName()).isVisible();
        productPage.addProductToFavorites();
        assertThat(productPage.productSuccessfullyAddedToFavorites()).isVisible();
    }

    @When("I try to add the product to my favorites")
    public void i_try_to_add_the_product_to_my_favorites() {
        assertThat(productPage.productName()).isVisible();
        productPage.addProductToFavorites();
    }

    @Then("I should see the unauthorized error message {string}")
    public void i_should_see_the_unauthorized_error_message(String errorMessage) {
        assertThat(productPage.unauthorizedMessage(errorMessage)).isVisible();
    }

}
