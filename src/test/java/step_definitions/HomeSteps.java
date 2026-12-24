package step_definitions;

import api.models.Customer;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.LocatorAssertions;
import context.TestContext;
import context.UserContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import utils.ListUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomeSteps {
    private final HomePage homePage;
    private final TestContext testContext;
    private final UserContext userContext;

    public HomeSteps(HomePage homePage, TestContext testContext, UserContext userContext) {
        this.homePage = homePage;
        this.testContext = testContext;
        this.userContext = userContext;
    }

    @Given("I am on the home page")
    public void i_am_on_the_home_page() {
        homePage.navigateToHomePage();
    }

    @When("I search for {string}")
    public void i_search_for(String productName) {
        homePage.searchProduct(productName);
    }

    @And("I click on the search button")
    public void i_click_on_the_search_button() {
        homePage.clickSearchButton();
    }

    @Then("I should see products containing {string}")
    public void i_should_see_products_containing(String productName) {
        assertThat(homePage.searchCaption()).isVisible();
        assertThat(homePage.searchCaption()).containsText(homePage.searchTerm().innerText());
        Locator products = homePage.productTitles();
        System.out.println(products.allInnerTexts());

        assertThat(products.first()).isVisible();
        for (Locator product : products.all()) {
            assertThat(product).containsText(Pattern.compile(productName, Pattern.CASE_INSENSITIVE));
        }
    }

    @When("I open the product sheet {string}")
    public void i_open_the_product_sheet(String productName) {
        assertThat(homePage.productTitles().first()).isVisible();

        // Store listedName to the TestContext class
        Locator targetCard = homePage.products().filter(new Locator.FilterOptions().setHasText(productName));

        Locator productTitles = homePage.productTitles();
        System.out.println(productTitles.allInnerTexts());
        String listedName = productTitles.filter(new Locator.FilterOptions().setHasText(productName)).innerText().trim();
        testContext.setListedName(listedName);

        // Store listedPrice to the TestContext class
        String listedPrice = targetCard.locator("[data-test=\"product-price\"]").innerText();
        testContext.setListedPrice(listedPrice);
        homePage.openProduct(productName);
    }

    @When("I go to Sign in page")
    public void i_go_to_sign_in_page() {
        homePage.clickSignInButton();
    }

    @Then("I should see the message {string}")
    public void i_should_see_the_message(String message) {
        int resultCount = homePage.getSearchResultCount();
        assertThat(homePage.products()).hasCount(resultCount);
        assertThat(homePage.noResults()).hasText(message);
    }

    @Then("I should be logged in with {string}")
    public void i_should_be_logged_in_with(String username) {
        assertThat(homePage.loggedInWith()).hasText(username);
    }

    @When("I check the {string} category")
    public void i_check_the_category(String category) {
        assertThat(homePage.productTitles().first()).isVisible();
        List<String> productTitlesBeforeFilter = homePage.productTitles().allInnerTexts();

        // Save products before filtering in TestContext
        testContext.setProductTitlesBeforeFilter(productTitlesBeforeFilter);

        homePage.checkCategory(category);
    }

    @Then("I should only see products from this list: {string}")
    public void i_should_only_see_products_from_this_list(String products) {
        Locator titles = homePage.productTitles();
        assertThat(titles.first()).isVisible();

        // "A, B, C" -> ["A", "B", "C"] (trimmed)
        String[] list = products.split(",");
        List<String> newList = Arrays.stream(list).map(String::trim).toList();

        // Start from all titles, then remove each expected product.
        // What remains are the intruders (titles not in the list).
        Locator intruders = titles;
        for (String product : newList) {
            intruders = intruders.filter(new Locator.FilterOptions().setHasNotText(product));
        }

        // Retries until the list is refreshed and no intruder is left
        assertThat(intruders).hasCount(0);
    }

    @When("I filter by the categories")
    public void i_filter_by_the_categories(List<String> categories) {
        testContext.setSelectedCategories(categories);

        // Check each category from categories
        for (String category : categories) {
            homePage.checkCategory(category);
        }
    }

    @Then("every product should belong to one of these categories")
    public void every_product_should_belong_to_one_of_these_categories() {
        List<String> list = testContext.getSelectedCategories();

        Locator titles = homePage.productTitles();

        String joinedStrings = String.join("|", list);

        Pattern pattern = Pattern.compile(joinedStrings, Pattern.CASE_INSENSITIVE);
        assertThat(titles.filter(
                new Locator.FilterOptions().setHasNotText(pattern))).hasCount(0);
        assertThat(titles.first()).containsText(pattern);

        for (String category : list) {
            Locator matching = titles.filter(
                    new Locator.FilterOptions().setHasText(category));
            assertThat(matching.first()).containsText(
                    category, new LocatorAssertions.ContainsTextOptions().setIgnoreCase(true));
        }
    }

    @When("I remove the category filter {string}")
    public void i_remove_the_category_filter(String category) {
        homePage.uncheckCategory(category);
    }

    @Then("I should see products outside the {string} category again")
    public void i_should_see_products_outside_the_category_again(String category) {
        Locator productTitlesAfterUncheck = homePage.productTitles();

        assertThat(productTitlesAfterUncheck).hasText(testContext.getProductTitlesBeforeFilter().toArray(new String[0]));
        Locator matching = productTitlesAfterUncheck.filter(new Locator.FilterOptions().setHasNotText(category));
        assertThat(matching.first()).isVisible();
    }

    @When("I sort the products in {string}")
    public void i_sort_the_products_in(String value) {
        // Store product list to compare it after the sorting is done so we now that if the list is
        // different, that the sorting is done
        // Get list of prices
        assertThat(homePage.productPrices().first()).isVisible();
        List<String> prices = homePage.productPrices().allInnerTexts();

        // Sorting products
        homePage.sortProducts(value);
    }

    @Then("I should see the products correctly sorted in {string}")
    public void i_should_see_the_products_correctly_sorted_in(String order) {
        assertThat(homePage.productPrices().first()).isVisible();
        assertThat(homePage.productTitles().first()).isVisible();

        List<String> prices = homePage.productPrices().allInnerTexts();
        List<String> titles = homePage.productTitles().allInnerTexts();

        // Cleaning up the product prices by removing the '$' symbol
        List<Double> pricesDouble = ListUtils.parsePrices(prices);

        // Check if the list is correctly sorted
        switch (order) {
            case "Price (Low - High)":
                Assert.assertTrue(ListUtils.isSorted(pricesDouble, Comparator.naturalOrder()), "The list of products is not ordered in " + order + " order!"
                        + "\nOrder: " + pricesDouble);
                break;
            case "Price (High - Low)":
                Assert.assertTrue(ListUtils.isSorted(pricesDouble, Comparator.reverseOrder()), "The list of products is not ordered in " + order + " order!"
                        + "\nOrder: " + pricesDouble);
                break;
            case "Name (A - Z)":
                Assert.assertTrue(ListUtils.isSorted(titles, String.CASE_INSENSITIVE_ORDER), "The list of products is not ordered in " + order + " order!"
                        + "\nOrder: " + titles);
                break;
            case "Name (Z - A)":
                Assert.assertTrue(ListUtils.isSorted(titles, String.CASE_INSENSITIVE_ORDER.reversed()), "The list of products is not ordered in " + order + " order!"
                        + "\nOrder: " + titles);
                break;
        }
    }

    @And("I am on the product page of {string}")
    public void i_am_on_the_product_page_of(String productName) {
        homePage.openProduct(productName);
    }

    @And("I go to Contact page")
    public void i_go_to_contact_page() {
        homePage.clickContactButton();
    }

    @Then("I should see my name in the menu")
    public void i_should_see_my_name_in_the_menu() {
        Customer customer = userContext.get("customer");
        String firstName = customer.firstName();
        String lastName = customer.lastName();
        String fullName = firstName + " " + lastName;
        assertThat(homePage.loggedInWith()).hasText(fullName);
    }
}
