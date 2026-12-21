package step_definitions.hooks;

import api.clients.UserApiClient;
import browser.BrowserManager;
import context.UserContext;
import io.cucumber.java.*;
import pages.FavoritesPage;
import pages.HomePage;
import pages.LoginPage;

public class Hooks {
    //picocontainer dependency used for dependency injection
    private final BrowserManager browserManager;
    private final HomePage homePage;
    private final LoginPage loginPage;
    private final FavoritesPage favoritesPage;
    private final UserContext userContext;

    public Hooks(BrowserManager browserManager, HomePage homePage, LoginPage loginPage, FavoritesPage favoritesPage, UserContext userContext) {
        this.browserManager = browserManager;
        this.homePage = homePage;
        this.loginPage = loginPage;
        this.favoritesPage = favoritesPage;
        this.userContext = userContext;
    }

    //Runs before each test
    @Before(order = 0)
    public void setup() {
        browserManager.setUp();
    }

    @Before(value = "@authenticated", order = 10)   // runs after the browser is up
    public void login() {
        homePage.navigateToHomePage();
        homePage.clickSignInButton();
        // Create new customer and use it to login
        UserApiClient userApiClient = new UserApiClient();
        userApiClient.registerClient(userContext);
        String email = userContext.get("email");
        String password = userContext.get("password");
        loginPage.login(email, password);
        loginPage.goToHomePage();
    }


    @After(value = "@favorites", order = 10)        // runs first at the end: needs the browser still open
    public void cleanFavorites() {
        System.out.println("Cleaning favorites...");

        browserManager.getPage().waitForResponse(
                response -> response.url().equals("https://api.practicesoftwaretesting.com/favorites")
                        && response.request().method().equals("GET")
                        && response.status() == 200,
                () -> homePage.navigate("https://practicesoftwaretesting.com/account/favorites")
        );
        favoritesPage.deleteFavorites();
    }

    //Runs after each test
    @After(order = 0)
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = browserManager.takeScreenshot();
                scenario.attach(screenshot, "image/png", "screenshot");
            }
        } finally {
            browserManager.tearDown(scenario.getName());
        }
    }
}
