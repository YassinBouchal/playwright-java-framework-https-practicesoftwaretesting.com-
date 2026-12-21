package browser;

import com.microsoft.playwright.*;
import org.testng.ITestResult;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BrowserManager {
    // Variables
    private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static final ThreadLocal<Page> page = new ThreadLocal<>();
    private static final Logger logger = Logger.getLogger(BrowserManager.class.getName());

    public Properties properties;

    // Constructor
    public BrowserManager() {
        properties = new Properties();
        Path configPath = Paths.get(System.getProperty("config.path",
                Paths.get(System.getProperty("user.dir"),
                        "src",
                        "main",
                        "resources",
                        "config.properties").toString()));

        try (InputStream input = Files.newInputStream(configPath)) {
            properties.load(input);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to load properties file!");
        }
    }

    // page getter
    public Page getPage() {
        return page.get(); // get() method is accessible thanks to the ThreadLocal class
    }

    // page setter
    public void setPage(Page newPage) {
        page.set(newPage);
    }

    // context getter
    public BrowserContext getContext() {
        return context.get();
    }

    public byte[] takeScreenshot() {
        if (page.get() == null) {
            throw new IllegalStateException("Page is not initialized.");
        }
        return page.get().screenshot();
    }

    public void setUp() {
        logger.info("Setting up Playwright...");
        // Get viewport size of screen
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) screenSize.getWidth();
        int height = (int) screenSize.getHeight();

        try {
            playwright.set(Playwright.create());

            String browserType = System.getProperty("BROWSER");
            if (browserType == null || browserType.isEmpty()) {
                browserType = properties.getProperty("browser", "chromium");
            }

            switch (browserType.toLowerCase()) {
                case "chromium":
                    browser.set(playwright.get().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
                    break;
                case "firefox":
                    browser.set(playwright.get().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));
                    break;
                case "safari":
                    browser.set(playwright.get().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
                    break;
                default:
                    logger.warning("Unsupported browser type: " + browserType + ". Defaulting to chromium.");
                    browser.set(playwright.get().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
                    break;

            }
            context.set(browser.get().newContext(new Browser.NewContextOptions().setViewportSize(width, height)));
            // Start tracing before creating / navigating a page.
            context.get().tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true));
            page.set(context.get().newPage());

            //Set timeouts from properties file or use default values
            int navigationTimeout = Integer.parseInt(properties.getProperty("navigation.timeout", "45000"));
            int actionTimeout = Integer.parseInt(properties.getProperty("action.timeout", "15000"));
            page.get().setDefaultNavigationTimeout(navigationTimeout);
            page.get().setDefaultTimeout(actionTimeout);
            logger.info("Playwright setup complete!");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to setup Playwright!", e);
        }
    }

    public void tearDown(String scenarioName) {
        try {
            logger.info("Tearing down Playwright...");
            if (page.get() != null) page.get().close();
            // Stop tracing and export it into a zip archive.
            Files.createDirectories(Paths.get("traces"));

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String fileName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_")
                    + "_" + timestamp + ".zip";

            context.get().tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("traces", fileName)));

            if (context.get() != null) context.get().close();
            if (browser.get() != null) browser.get().close();
            if (playwright.get() != null) playwright.get().close();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to close Playwright resources!", e);
        }
        logger.info("Playwright teardown complete!");
    }
}
