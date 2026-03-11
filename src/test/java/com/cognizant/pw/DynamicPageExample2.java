package com.cognizant.pw;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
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
        return page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Start"));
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
        assertThat(heading()).containsText("Example 2: Element rendered after the fact");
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
