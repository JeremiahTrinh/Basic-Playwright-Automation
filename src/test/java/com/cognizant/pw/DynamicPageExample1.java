package com.cognizant.pw;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicPageExample1 {
    private final Page page;

    // Locators
    private Locator heading() {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions()
                        .setName("Example 1: Element on page that is hidden")
                        .setLevel(4));
    }

    private Locator startButton() {
        return page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Start"));
    }

    private Locator dynamicElement() {
        return page.getByText("Hello World!");
    }

    public DynamicPageExample1(Page page) {
        this.page = page;
    }

    public DynamicPageExample1 loadDynamicElement() {
        assertStartButtonVisible();
        startButton().click();
        return this;
    }

    public void assertIsDisplayed() {
        assertThat(heading()).containsText("Example 1: Element on page that is hidden");
        assertThat(heading()).isVisible();
    }

    public void assertStartButtonVisible() {
        assertThat(startButton()).containsText("Start");
        assertThat(startButton()).isVisible();
    }

    public void assertDynamicElementVisible() {
        assertThat(dynamicElement()).containsText("Hello World!");
        assertThat(dynamicElement()).isVisible();
    }
}
