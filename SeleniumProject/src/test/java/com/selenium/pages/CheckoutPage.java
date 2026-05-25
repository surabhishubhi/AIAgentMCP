package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the Checkout page
 */
public class CheckoutPage extends BasePage {
    // Locators
    private By cartTable = By.cssSelector(".table");
    private By firstItemInTable = By.cssSelector(".table tbody tr td:nth-child(1)");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // Methods
    public void waitForCheckoutPageToLoad() {
        waitForElementVisibility(cartTable);
        System.out.println("✓ Checkout page loaded");
    }

    public void verifyProductInCart(String productName) {
        waitForCheckoutPageToLoad();
        WebElement firstItem = driver.findElement(firstItemInTable);
        String itemText = firstItem.getText();
        assert itemText.toLowerCase().contains(productName.toLowerCase()) : 
            "Product not found in checkout. Expected: " + productName + ", Found: " + itemText;
        System.out.println("✓ Verified product in checkout: " + itemText);
    }

    public String getFirstItemInCart() {
        waitForCheckoutPageToLoad();
        return getText(firstItemInTable);
    }
}
