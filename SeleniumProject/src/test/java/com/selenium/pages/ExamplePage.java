package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for Example.com website
 */
public class ExamplePage extends BasePage {
    private static final String EXAMPLE_URL = "https://www.example.com";

    // Locators
    private By pageHeading = By.tagName("h1");

    public ExamplePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // Methods
    public void navigateToExamplePage() {
        navigateTo(EXAMPLE_URL);
        System.out.println("✓ Navigated to: " + EXAMPLE_URL);
    }

    public void verifyPageTitle() {
        String title = getPageTitle();
        assert title.contains("Example") : "Page title does not contain 'Example'";
        System.out.println("✓ Page title verified: " + title);
    }

    public void verifyPageUrl() {
        String currentUrl = getCurrentUrl();
        assert currentUrl.equals(EXAMPLE_URL + "/") || currentUrl.equals(EXAMPLE_URL) 
            : "URL does not match expected value";
        System.out.println("✓ Page URL verified: " + currentUrl);
    }

    public void verifyPageHeading() {
        waitForElementVisibility(pageHeading);
        assert isElementDisplayed(pageHeading) : "Heading element is not displayed";
        System.out.println("✓ Page heading verified: " + getText(pageHeading));
    }
}
