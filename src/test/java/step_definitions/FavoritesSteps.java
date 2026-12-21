package step_definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FavoritesPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FavoritesSteps {
    private final FavoritesPage favoritesPage;

    public FavoritesSteps(FavoritesPage favoritesPage) {
        this.favoritesPage = favoritesPage;
    }

    @Then("the product should be displayed in the favorites page")
    public void the_product_should_be_displayed_in_the_favorites_page() {
        favoritesPage.navigate("https://practicesoftwaretesting.com/account/favorites");
        assertThat(favoritesPage.favoritesTitle()).isVisible();
        assertThat(favoritesPage.productName()).isVisible();
    }

    @And("I navigate to My favorites page")
    public void i_navigate_to_my_favorites_page() {
        favoritesPage.navigateToFavorites();
    }

    @And("the product added {string} is present")
    public void the_product_added_is_present(String productName) {
        assertThat(favoritesPage.productName()).hasText(productName);
    }

    @When("I remove {string} from my favorites")
    public void i_remove_from_my_favorites(String productName) {
        favoritesPage.deleteFavoritesByProductName(productName);
    }

    @Then("{string} should no longer be displayed in my favorites")
    public void should_no_longer_be_displayed_in_my_favorites(String productName) {
        assertThat(favoritesPage.noFavoritesMessage()).isVisible();
    }
}
