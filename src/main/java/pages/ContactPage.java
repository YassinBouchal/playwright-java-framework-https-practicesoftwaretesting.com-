package pages;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import pages.base.BasePage;

public class ContactPage extends BasePage {

    public ContactPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public void fillInFirstNameAndLastName(String firstName, String lastName) {
        byDataTest("first-name").fill(firstName);
        byDataTest("last-name").fill(lastName);
    }

    public void fillInEmailAddress(String emailAddress) {
        byDataTest("email").fill(emailAddress);
    }

    public void selectSubject(String subject) {
        if (subject != null && !subject.isEmpty()) {
            byDataTest("subject").selectOption(subject);
        }
    }

    public void fillInMessage(String message) {
        byDataTest("message").fill(message);
    }

    public void clickSendButton() {
        byDataTest("contact-submit").click();
    }

    public Locator errorMessageFor(String field) {
        return switch (field) {
            case "firstName" -> byDataTest("first-name-error");
            case "lastName" -> byDataTest("last-name-error");
            case "email" -> byDataTest("email-error");
            case "subject" -> byDataTest("subject-error");
            case "message" -> byDataTest("message-error");
            default -> throw new IllegalArgumentException("Element not found " + field);
        };
    }

    public Locator successContactMessage() {
        return getBrowserManager().getPage().locator(".alert-success");
    }

    public Locator errorEmailMessage() {
        return byText("Email format is invalid");
    }

    public Locator errorFirstNameMessage() {
        return byText("First name is required");
    }

    public Locator errorLastNameMessage() {
        return byText("Last name is required");
    }

    public Locator errorSubjectMessage() {
        return byText("Subject is required");
    }
}
