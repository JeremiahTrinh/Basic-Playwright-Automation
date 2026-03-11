package com.cognizant.pw;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DynamicElementTest extends BaseTest {

    private DynamicPage dynamicPage;

    @BeforeEach
    void setupPage() {
        navigateTo("/dynamic_loading");
        dynamicPage = new DynamicPage(page);
    }

    @Test
    @DisplayName("Loading Dynamic Page Element From Example 1")
    void testPageExample1() {
        dynamicPage.assertIsDisplayed();
        DynamicPageExample1 dynamicPageExample1 = dynamicPage
                .navigate1()
                .loadDynamicElement();

        dynamicPageExample1.assertIsDisplayed();
        dynamicPageExample1.assertDynamicElementVisible();
    }

    @Test
    @DisplayName("Loading Dynamic Page Element From Example 2")
    void testPageExample2() {
        dynamicPage.assertIsDisplayed();
        DynamicPageExample2 dynamicPageExample2 = dynamicPage
                .navigate2()
                .loadDynamicElement();

        dynamicPageExample2.assertIsDisplayed();
        dynamicPageExample2.assertDynamicElementVisible();
    }
}
