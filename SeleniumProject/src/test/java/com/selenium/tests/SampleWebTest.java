package com.selenium.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.selenium.base.BaseTest;
import com.selenium.pages.ExamplePage;

/**
 * Sample Selenium Test Class demonstrating web automation with Page Object Model
 * Uses TestNG framework
 */
public class SampleWebTest extends BaseTest {
    private ExamplePage examplePage;

    @BeforeMethod
    @Override
    public void setUp() {
        super.setUp();
        examplePage = new ExamplePage(driver, wait);
    }

    @Test
    public void testPageTitle() {
        // Navigate to website and verify title
        examplePage.navigateToExamplePage();
        examplePage.verifyPageTitle();
        System.out.println("✓ Page title test passed");
    }

    @Test
    public void testPageURL() {
        // Navigate to website and verify URL
        examplePage.navigateToExamplePage();
        examplePage.verifyPageUrl();
        System.out.println("✓ Page URL test passed");
    }

    @Test
    public void testPageElement() {
        // Navigate to website and verify heading element
        examplePage.navigateToExamplePage();
        examplePage.verifyPageHeading();
        System.out.println("✓ Page element test passed");
    }
}
