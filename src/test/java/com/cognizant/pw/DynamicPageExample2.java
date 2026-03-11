package com.cognizant.pw;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicPageExample2 {
    private final Page page;

    // Locators
    private Locator heading() {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions()
                        .setName("Example 2: Element rendered after the fact")
                        .setLevel(4));
    }

    private Locator startButton() {
        return page.getByText("Start");
    }

    private Locator dynamicElement() {
        return page.getByText("Hello World!");
    }

    public DynamicPageExample2(Page page) {
        this.page = page;
    }

    public DynamicPageExample2 loadDynamicElement() {
        assertStartButtonVisible();
        startButton().click();
        return this;
    }

    public void assertIsDisplayed() {
        assertThat(heading()).isVisible();
        assertThat(heading()).containsText("Example 1: Element on page that is hidden");
    }

    public void assertStartButtonVisible() {
        assertThat(startButton()).isVisible();
        assertThat(startButton()).containsText("Start");

    }

    public void assertDynamicElementVisible() {
        assertThat(dynamicElement()).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(30000));
        assertThat(dynamicElement()).containsText("Hello World!");
    }
}
