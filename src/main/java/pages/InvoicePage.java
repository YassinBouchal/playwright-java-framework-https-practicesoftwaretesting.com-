package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import pages.base.BasePage;

public class InvoicePage  extends BasePage {
    public InvoicePage(BrowserManager browserManager) {
        super(browserManager);
    }

    public Locator invoiceNumberRow() {
        return getBrowserManager().getPage().getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("INV-"));
    }
}
