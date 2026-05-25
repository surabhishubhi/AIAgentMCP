package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

/**
 * Page object for the Shop/Products page
 */
public class ShopPage extends BasePage {
    // Locators
    private By productCards = By.cssSelector(".card.h-100");
    private By productName = By.cssSelector("h4 a");
    private By addToCartButton = By.cssSelector(".card-footer button");
    private By checkoutLink = By.partialLinkText("Checkout");

    public ShopPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // Methods
    public void waitForProductsToLoad() {
        waitForElementVisibility(productCards);
        System.out.println("✓ Products loaded");
    }

    public void addProductToCart(String productNameToFind) {
        waitForProductsToLoad();
        List<WebElement> products = driver.findElements(productCards);
        System.out.println("✓ Found " + products.size() + " products");

        boolean productFound = false;
        for (WebElement product : products) {
            String name = product.findElement(productName).getText();
            System.out.println("  - Product found: " + name);

            if (name.toLowerCase().contains(productNameToFind.toLowerCase())) {
                WebElement button = product.findElement(addToCartButton);
                button.click();
                System.out.println("✓ " + name + " added to cart");
                productFound = true;
                break;
            }
        }

        assert productFound : productNameToFind + " was not found in the product list";
    }

    public void proceedToCheckout() {
        click(checkoutLink);
        System.out.println("✓ Proceeded to checkout");
    }

    public List<WebElement> getAllProducts() {
        waitForProductsToLoad();
        return driver.findElements(productCards);
    }

    public String getProductNameByElement(WebElement product) {
        return product.findElement(productName).getText();
    }
}

