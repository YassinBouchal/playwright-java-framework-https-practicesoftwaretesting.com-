package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import pages.base.BasePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FavoritesPage extends BasePage {

    public FavoritesPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Locator product() {
        return getBrowserManager().getPage().locator(".card");
    }

    public void deleteFavoritesByProductName(String productName) {

        Locator product = product()
                .filter(new Locator.FilterOptions().setHasText(productName));

        product.locator("[data-test='delete']").click();
    }

    public void deleteFavorites() {
        Locator favorites = getBrowserManager().getPage().locator(".card");
        Locator emptyMessage = noFavoritesMessage();
        Locator loaded = favorites.first().or(emptyMessage);

        // 1) Wait until the page is loaded: either a favorite is visible or the "empty" message
        assertThat(loaded).isVisible();

        System.out.println("Favorites found: " + favorites.count());

        // 2) Always delete the first one, then wait for the count to drop
        while (favorites.count() > 0) {
            int before = favorites.count();
            System.out.println("Deleting favorite. Count before: " + before);

            favorites.first().locator("[data-test='delete']").click();
            assertThat(favorites).hasCount(before - 1);

            System.out.println("Count after: " + favorites.count());
        }
    }

    public Locator productName() {
        return byDataTest("product-name");
    }

    public Locator favoritesTitle() {
        return byDataTest("page-title");
    }

    public Locator noFavoritesMessage() {
        return getBrowserManager().getPage().getByText("There are no favorites yet.");
    }

    public void navigateToFavorites() {
        getBrowserManager().getPage().waitForResponse(
                response -> response.url().contains("/favorites") && response.request().method().equals("GET"),
                // Triggers the response
                () -> navigate("https://practicesoftwaretesting.com/account/favorites")
        );
    }
}
