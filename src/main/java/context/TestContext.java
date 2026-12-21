package context;

import com.microsoft.playwright.Locator;

import java.util.List;

public class TestContext {
    private final ThreadLocal<String> listedName = ThreadLocal.withInitial(() -> null);
    private final ThreadLocal<String> listedPrice = ThreadLocal.withInitial(() -> null);
    private final ThreadLocal<List<String>> selectedCategories = ThreadLocal.withInitial(() -> null);
    private final ThreadLocal<List<String>> productTitlesBeforeFilter = ThreadLocal.withInitial(() -> null);
    private final ThreadLocal<List<String>> productPricesBeforeSorting = ThreadLocal.withInitial(() -> null);
    private final ThreadLocal<String> invoiceNumber = ThreadLocal.withInitial(() -> null);

    public String getListedName() {
        return listedName.get();
    }

    public String getListedPrice() {
        return listedPrice.get();
    }

    public List<String> getSelectedCategories() {
        return selectedCategories.get();
    }

    public List<String> getProductTitlesBeforeFilter() {
        return productTitlesBeforeFilter.get();
    }

    public List<String> getProductPricesBeforeSorting() {
        return productPricesBeforeSorting.get();
    }

    public String getInvoiceNumber() {
        return invoiceNumber.get();
    }

    public void setListedName(String listedName) {
        this.listedName.set(listedName);
    }

    public void setListedPrice(String listedPrice) {
        this.listedPrice.set(listedPrice);
    }

    public void setSelectedCategories(List<String> selectedCategories) {
        this.selectedCategories.set(selectedCategories);
    }

    public void setProductTitlesBeforeFilter(List<String> productTitlesBeforeFilter) {
        this.productTitlesBeforeFilter.set(productTitlesBeforeFilter);
    }

    public void setProductPricesBeforeSorting(List<String> productPricesBeforeSorting) {
        this.productPricesBeforeSorting.set(productPricesBeforeSorting);
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber.set(invoiceNumber);
    }
}