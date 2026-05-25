package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the Login page
 * URL: https://rahulshettyacademy.com/loginpagePractise/
 */
public class LoginPage extends BasePage {
    private static final String LOGIN_URL = "https://rahulshettyacademy.com/loginpagePractise/";

    // Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By signInButton = By.id("signInBtn");
    private By errorMessage = By.cssSelector(".alert-danger");
    private By pageHeading = By.cssSelector("h1");
    private By shopLink = By.partialLinkText("Shop");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // Methods
    public void navigateToLoginPage() {
        navigateTo(LOGIN_URL);
        System.out.println("✓ Navigated to: " + LOGIN_URL);
    }

    public void verifyPageTitle() {
        String pageTitle = getPageTitle();
        assert pageTitle.contains("Login") : "Page title does not contain 'Login'";
        System.out.println("✓ Page title verified: " + pageTitle);
    }

    public void enterUsername(String username) {
        sendKeys(usernameField, username);
        System.out.println("✓ Username entered: " + username);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
        System.out.println("✓ Password entered");
    }

    public void clickSignInButton() {
        click(signInButton);
        System.out.println("✓ Sign in button clicked");
    }

    public void verifyErrorMessage() {
        waitForElementVisibility(errorMessage);
        String error = getText(errorMessage);
        System.out.println("✓ Error message displayed: " + error);
        assert isElementDisplayed(errorMessage) : "Error message not displayed";
    }

    public void verifyPageElements() {
        assert isElementDisplayed(usernameField) : "Username field not displayed";
        System.out.println("✓ Username field found and displayed");

        assert isElementDisplayed(passwordField) : "Password field not displayed";
        System.out.println("✓ Password field found and displayed");

        assert isElementDisplayed(signInButton) : "Sign in button not displayed";
        System.out.println("✓ Sign in button found and displayed");

        String buttonText = getText(signInButton);
        System.out.println("✓ Sign in button text: " + buttonText);
    }

    public void clickShopLink() {
        try {
            click(shopLink);
            System.out.println("✓ Navigated to Shop page");
        } catch (Exception e) {
            System.out.println("Note: Shop link not found, may already be on shop page");
        }
    }

    public String getCurrentPageUrl() {
        String url = getCurrentUrl();
        System.out.println("✓ Current URL: " + url);
        return url;
    }

    public boolean isOnLoginPage() {
        return getCurrentUrl().equals(LOGIN_URL);
    }
}
