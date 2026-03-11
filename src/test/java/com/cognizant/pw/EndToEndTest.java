package com.cognizant.pw;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class EndToEndTest extends BaseTest {
    @Test
    @DisplayName("Full End-to-End Test Flow")
    void testEndToEnd() {
        String baseUrl = "https://the-internet.herokuapp.com/";
        LoginPage loginPage = new LoginPage(page, baseUrl);
        DashboardPage dashboard = loginPage
                .navigate()
                .login("tomsmith", "SuperSecretPassword!");
        dashboard.assertIsDisplayed();
        dashboard.assertUserName("Test User");

        navigateTo("/checkboxes");
        CheckboxPage checkboxPage = new CheckboxPage(page);
        checkboxPage.assertIsDisplayed();
        checkboxPage.uncheckAllBoxes();
        checkboxPage.assertAllBoxesUnchecked();
        checkboxPage.checkAllBoxes();
        checkboxPage.assertAllBoxesChecked();

        navigateTo("/dynamic_loading");
        DynamicPage dynamicPage = new DynamicPage(page);
        dynamicPage.assertIsDisplayed();

        DynamicPageExample1 dynamicPageExample1 = dynamicPage
                .navigate1()
                .loadDynamicElement();
        dynamicPageExample1.assertIsDisplayed();
        dynamicPageExample1.assertDynamicElementVisible();

        navigateTo("/dynamic_loading");
        dynamicPage.assertIsDisplayed();
        DynamicPageExample2 dynamicPageExample2 = dynamicPage
                .navigate2()
                .loadDynamicElement();
        dynamicPageExample2.assertIsDisplayed();
        dynamicPageExample2.assertDynamicElementVisible();
    }
}
